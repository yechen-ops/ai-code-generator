package top.ruanlitao.aicodegenerator.common;

import top.ruanlitao.aicodegenerator.exception.ErrorCode;

/**
 * @author heyuan
 * @create 2025/8/28 15:16
 * @description 统一返回结果工具类
 */
public class ResultUtil {

    /**
     * 成功
     *
     * @param data 数据
     * @param <T>  数据类型
     * @return 响应
     */
    public static <T> R<T> success(T data) {
        return new R<>(0, data, "ok");
    }

    /**
     * 失败
     *
     * @param errorCode 错误码
     * @return 响应
     */
    public static <T> R<T> error(ErrorCode errorCode) {
        return new R<>(errorCode);
    }

    /**
     * 失败
     *
     * @param code    错误码
     * @param message 错误信息
     * @return 响应
     */
    public static <T> R<T> error(int code, String message) {
        return new R<>(code, null, message);
    }

    /**
     * 失败
     *
     * @param errorCode 错误码
     * @return 响应
     */
    public static <T> R<T> error(ErrorCode errorCode, String message) {
        return new R<>(errorCode.getCode(), null, message);
    }
}

