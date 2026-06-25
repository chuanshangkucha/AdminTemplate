package online.kucha.common.exception;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;

import lombok.NonNull;
import online.kucha.common.exception.enums.ErrorCode;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.servlet.http.HttpServletRequest;
import javax.validation.ConstraintViolationException;
import java.time.LocalDateTime;
import java.time.temporal.Temporal;
import java.util.Date;
import java.util.stream.Collectors;

import lombok.extern.slf4j.Slf4j;
/**
 * <h2>全局异常处理器</h2>
 * <p>
 * 该类使用 {@link RestControllerAdvice} 对全系统的异常进行统一拦截与处理。
 * 它将不同类型的异常封装为标准的 {@link ApiError} 契约对象，确保 API 接口返回的
 * 响应格式具有高度的一致性。
 * </p>
 *
 * <h3>核心功能：</h3>
 * <ul>
 * <li><b>自定义业务异常：</b> 统一处理 {@link BusinessException}，映射特定的错误码。</li>
 * <li><b>请求体格式错误：</b> 针对 JSON 解析失败（如类型不匹配）提供友好的提示。</li>
 * <li><b>兜底异常处理：</b> 捕获未知的 {@link Exception}，返回统一的 500 服务器内部错误。</li>
 * </ul>
 *
 * @author kucha
 * @since 1.0
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 处理 {@link BusinessException} 业务异常。
     *
     * @param e 业务逻辑中抛出的异常
     * @return 包含错误状态码和消息的 {@link ResponseEntity}
     */
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiError> handleBusinessException(BusinessException e, HttpServletRequest request) {
        ErrorCode error = e.getErrorCode();
        ApiError apiError = ApiError.builder()
                .status(error.getStatus())
                .code(error.getCode())
                .path(request.getRequestURI())
                .timestamp(LocalDateTime.now())
                .message(e.getMessage())
                .build();
        return ResponseEntity.status(error.getStatus()).body(apiError);
    }


    /**
     * 处理未知系统异常（兜底方案）。
     * <p>默认返回 HTTP 500 状态码，用于屏蔽底层错误细节，防止敏感信息泄露。</p>
     *
     * @param e       发生的未知异常
     * @param request 当前 HTTP 请求上下文
     * @return 统一的系统内部错误信息
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleException(Exception e, HttpServletRequest request) {
        log.error("系统发生未捕获异常，路径: {}, 错误信息: ", request.getRequestURI(), e);
        ApiError error = ApiError.builder()
                .status(500)
                .code("INTERNAL_SERVER_ERROR")
                .message("系统内部错误")
                .path(request.getRequestURI())
                .timestamp(LocalDateTime.now())
                .build();
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
    /**
     * 处理 HTTP 消息不可读异常。
     * <p>主要针对前端传递的 JSON 数据与后端定义的 DTO 属性类型不匹配的情况，例如：
     * 字段应为数字却传了字符串。</p>
     *
     * @param e       {@link HttpMessageNotReadableException}
     * @param request 当前 HTTP 请求上下文
     * @return 包含明确解析错误信息的 {@link ResponseEntity}
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiError> handleMessageNotReadable(
            HttpMessageNotReadableException e, HttpServletRequest request) {
        String message = "请求参数格式错误";
        if (e.getCause() instanceof InvalidFormatException) {
            InvalidFormatException ife = (InvalidFormatException) e.getCause();

            // 安全获取字段名，防止空列表导致 IndexOutOfBoundsException
            String fieldName = "未知字段";
            if (ife.getPath() != null && !ife.getPath().isEmpty()) {
                fieldName = ife.getPath().get(ife.getPath().size() - 1).getFieldName();
            }
            String expectedType = getExpectedType(ife);
            message = String.format("参数[%s]格式不正确，请检查输入", fieldName);
            // 详细信息仅记录日志，不暴露给前端
            log.warn("JSON解析失败 | URI: {} | 字段: {} | 期望: {} | 实际值: {}",
                    request.getRequestURI(), fieldName, expectedType, ife.getValue());
        }
        ApiError error = ApiError.builder()
                .status(400)
                .code("BAD_REQUEST")
                .message(message)
                .path(request.getRequestURI())
                .timestamp(LocalDateTime.now())
                .build();
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    /**
     * 辅助方法：根据 {@link InvalidFormatException} 获取期望的字段类型描述。
     *
     * @param ife 异常对象
     * @return 可读的类型描述字符串
     */
    private static @NonNull String getExpectedType(InvalidFormatException ife) {
        Class<?> targetType = ife.getTargetType();

        // 动态判断期望类型
        String expectedType = "未知";
        if (targetType != null) {
            if (Date.class.isAssignableFrom(targetType) || Temporal.class.isAssignableFrom(targetType)) {
                expectedType = "日期时间格式";
            } else if (Number.class.isAssignableFrom(targetType)) {
                expectedType = "数字";
            } else if (Boolean.class.isAssignableFrom(targetType)) {
                expectedType = "布尔值 (true/false)";
            } else {
                expectedType = targetType.getSimpleName();
            }
        }
        return expectedType;
    }
    /**
     * 处理 Bean Validation 校验失败异常。
     * <p>
     * 当使用 {@code @Validated} 注解对 Service 方法入参、路径变量或请求参数进行声明式校验时，
     * 若约束不满足，Spring 会抛出 {@link ConstraintViolationException}。
     * 本处理器将所有违规字段的属性路径与错误消息拼接为可读的动态详情，
     * 并统一封装为 HTTP 400 {@link ApiError} 响应，避免校验错误穿透至兜底 Handler 返回 500。
     * </p>
     *
     * <p><b>适用场景：</b></p>
     * <ul>
     *   <li>Service 层 {@code @Validated} + {@code @Valid} 方法参数校验</li>
     *   <li>Controller 层 {@code @RequestParam} / {@code @PathVariable} 上的约束校验</li>
     * </ul>
     *
     * <p><b>注意：</b>Controller 层 {@code @RequestBody} DTO 的校验失败由
     * {@code MethodArgumentNotValidException} 触发，不在本处理器覆盖范围内。</p>
     *
     * @param e       校验失败异常，包含所有违规约束的详细信息
     * @param request 当前 HTTP 请求上下文，用于提取请求路径
     * @return 包含拼接后校验错误详情的 400 响应
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ApiError> handleConstraintViolation(
            ConstraintViolationException e, HttpServletRequest request) {
        String detail = e.getConstraintViolations().stream()
                .map(v -> v.getPropertyPath() + ": " + v.getMessage())
                .collect(Collectors.joining("; "));

        ApiError error = ApiError.builder()
                .status(400).code("BAD_REQUEST").message(detail)
                .path(request.getRequestURI())
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.badRequest().body(error);
    }
}