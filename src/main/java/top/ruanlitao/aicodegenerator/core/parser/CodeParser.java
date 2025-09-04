package top.ruanlitao.aicodegenerator.core.parser;

/**
 * @author heyuan
 * @create 2025/9/4 14:30
 * @description 代码解析器策略接口
 */
public interface CodeParser<T> {

    /**
     * 解析代码
     *
     * @param content 待处理的内容
     * @return 解析结果
     */
    T parseCode(String content);
}
