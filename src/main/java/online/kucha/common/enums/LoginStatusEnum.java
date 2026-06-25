package online.kucha.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
/**
 * 登录状态枚举
 *
 * @author kucha
 */
@Getter
@AllArgsConstructor
public enum LoginStatusEnum {
    SUCCESS("Success", "登录成功"),
    FAIL("Error", "登录失败"),
    LOGOUT("Logout", "注销登录"),
    LOGIN("Login", "登录"),
    REGISTER("Register","注册");

    private final String code;
    private final String description;
}