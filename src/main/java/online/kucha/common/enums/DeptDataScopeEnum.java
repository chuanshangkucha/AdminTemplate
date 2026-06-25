package online.kucha.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
/**
 * 部门权限枚举
 *
 * @author kucha
 */
@Getter
@AllArgsConstructor
public enum DeptDataScopeEnum {
    ALL("1", "全部数据权限"),
    CUSTOM("2", "自定数据权限"),
    DEPT("3", "部门数据权限"),
    DEPT_AND_CHILD("4", "部门及以下数据权限"),
    SELF("5", "仅本人数据权限");

    private final String code;
    private final String description;
}
