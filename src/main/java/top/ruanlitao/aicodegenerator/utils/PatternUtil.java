package top.ruanlitao.aicodegenerator.utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author heyuan
 * @create 2025/9/4 14:35
 * @description 正则工具类
 */
public class PatternUtil {

    /**
     * 根据正则表达式提取代码
     *
     * @param content 待处理的内容
     * @param pattern 正则表达式
     * @return 提取的代码
     */
    public static String extractCodeByPattern(String content, Pattern pattern) {
        Matcher matcher = pattern.matcher(content);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }
}
