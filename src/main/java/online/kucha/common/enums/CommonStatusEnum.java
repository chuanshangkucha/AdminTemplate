package online.kucha.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
/**
 * 通用状态枚举
 *
 * @author kucha
 */
@Getter
@AllArgsConstructor
public enum CommonStatusEnum {
    NORMAL("0", "正常/成功"),
    DISABLE("1", "停用/失败"),
    YES("Y", "是"),
    NO("N", "否");
    private final String code;
    private final String desc;
}
