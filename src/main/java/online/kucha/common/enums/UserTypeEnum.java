package online.kucha.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 用户类型
 * @author kucha
 */
@Getter
@AllArgsConstructor
public enum UserTypeEnum {
    SYSTEM("00", "系统用户"),
    REGISTER("01", "注册用户");

    private final String code;
    private final String desc;
}
