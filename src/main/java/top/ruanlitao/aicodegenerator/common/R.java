package top.ruanlitao.aicodegenerator.common;

import lombok.Data;
import top.ruanlitao.aicodegenerator.exception.ErrorCode;

import java.io.Serializable;

/**
 * @author heyuan
 * @create 2025/8/28 15:15
 * @description 统一返回结果类
 */
@Data
public class R<T> implements Serializable {

    private int code;

    private T data;

    private String message;

    public R(int code, T data, String message) {
        this.code = code;
        this.data = data;
        this.message = message;
    }

    public R(int code, T data) {
        this(code, data, "");
    }

    public R(ErrorCode errorCode) {
        this(errorCode.getCode(), null, errorCode.getMessage());
    }
}

