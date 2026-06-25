package online.kucha.common.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 全局统一错误响应契约。
 * <p>遵循 <b>RFC 7807 规范<b/>，用于向前端返回标准化的错误信息。</p>
 * @author kucha
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ApiError {
    private int status;         // HTTP 状态码
    private String code;        // 业务自定义错误码（如 USER_NOT_FOUND）
    private String message;     // 给用户看的提示信息
    private String path;        // 请求路径
    private LocalDateTime timestamp;
}