package top.ruanlitao.aicodegenerator.enums;

import cn.hutool.core.util.StrUtil;
import lombok.Getter;

/**
 * @author heyuan
 * @create 2025/8/28 17:34
 * @description 用户角色枚举
 */
@Getter
public enum UserRoleEnum {

    USER("用户", "user"),

    ADMIN("管理员", "admin"),
    ;

    private final String role;

    private final String value;

    UserRoleEnum(String role, String value) {
        this.role = role;
        this.value = value;
    }

    /**
     * 根据 value 获取枚举
     *
     * @param value 枚举值
     * @return 枚举
     */
    public static String getEnumByValue(String value) {
        if (StrUtil.isBlank(value)) {
            return null;
        }
        for (UserRoleEnum roleEnum : UserRoleEnum.values()) {
            if (roleEnum.value.equals(value)) {
                return roleEnum.role;
            }
        }
        return null;
    }
}
