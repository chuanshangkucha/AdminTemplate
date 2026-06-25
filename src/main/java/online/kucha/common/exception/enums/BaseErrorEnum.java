package online.kucha.common.exception.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 业务错误码定义接口。
 * <p>通过实现该接口，统一系统内的错误定义标准，支持多语言扩展。</p>
 * @author kucha
 */
@Getter
@AllArgsConstructor
public enum BaseErrorEnum implements ErrorCode {


    BAD_REQUEST("SYSTEM","BAD_REQUEST", "请求参数错误", 400),
    UNAUTHORIZED("SYSTEM","UNAUTHORIZED", "未授权", 401),
    FORBIDDEN("SYSTEM","FORBIDDEN", "无权限访问", 403),
    INTERNAL_SERVER_ERROR("SYSTEM","INTERNAL_SERVER_ERROR", "系统内部错误", 500);


    private final String module;
    private final String code;
    private final String message;
    private final int status;

}