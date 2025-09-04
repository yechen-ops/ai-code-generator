package top.ruanlitao.aicodegenerator.enums;

import cn.hutool.core.util.ObjUtil;
import lombok.Getter;

/**
 * @author heyuan
 * @create 2025/9/4 09:58
 * @description 代码生成类型枚举
 */
@Getter
public enum CodeGenTypeEnum {

    HTML("原生 HTML 模式", "html"),

    MULTI_FILE("原生多文件模式", "multi_file"),
    ;

    private final String text;

    private final String value;

    CodeGenTypeEnum(String text, String value) {
        this.text = text;
        this.value = value;
    }

    /**
     * 根据 value 获取枚举
     *
     * @param value 枚举值
     * @return 枚举
     */
    public static CodeGenTypeEnum getEnumByValue(String value) {
        if (ObjUtil.isNull(value)) {
            return null;
        }
        for (CodeGenTypeEnum codeGenTypeEnum : CodeGenTypeEnum.values()) {
            if (codeGenTypeEnum.value.equals(value)) {
                return codeGenTypeEnum;
            }
        }
        return null;
    }
}
