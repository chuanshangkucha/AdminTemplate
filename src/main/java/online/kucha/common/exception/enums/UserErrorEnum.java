package online.kucha.common.exception.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum UserErrorEnum {
    USER_NOT_EXISTS("USER","NOT_EXISTS", "用户不存在", 404),
    CAPTCHA_ERROR("USER","CAPTCHA_ERROR", "验证码错误", 400),
    ROLE_BLOCKED("USER","ROLE_BLOCKED", "角色被锁定", 403),
    USER_BLOCKED("USER","BLOCKED", "用户被锁定", 403),
    PASSWORD_NOT_MATCH("USER","PASSWORD_NOT_MATCH", "密码不正确或不符合规范", 400),
    PASSWORD_RETRY_EXCEEDED("USER","PASSWORD_RETRY_EXCEEDED", "密码错误次数达到上限", 429),
    KICKED_OUT("USER","KICKED_OUT", "您已在别处登录，请重新登录", 401);
    private final String module;
    private final String code;
    private final String message;
    private final int status;
}
