package online.kucha.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 权限操作动作枚举
 * 
 * @author kucha
 */
@Getter
@AllArgsConstructor
public enum PermissionAction {

    ADD("add", "新增"),
    EDIT("edit", "修改"),
    REMOVE("remove", "删除"),
    EXPORT("export", "导出"),
    VIEW("view", "查看"),
    LIST("list", "查询");

    /** 权限标识符（与数据库/前端交互使用的值） */
    private final String code;

    /** 中文描述（用于日志、UI展示） */
    private final String description;

    /**
     * 根据 code 获取枚举实例
     * @param code 权限标识符
     * @return 对应的枚举，未匹配返回 null
     */
    public static PermissionAction getByCode(String code) {
        if (code == null) {
            return null;
        }
        for (PermissionAction action : values()) {
            if (action.getCode().equals(code)) {
                return action;
            }
        }
        return null;
    }
}
