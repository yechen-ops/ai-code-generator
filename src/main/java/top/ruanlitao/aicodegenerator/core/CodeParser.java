package top.ruanlitao.aicodegenerator.core;

import cn.hutool.core.util.StrUtil;
import top.ruanlitao.aicodegenerator.ai.model.HtmlCodeResult;
import top.ruanlitao.aicodegenerator.ai.model.MultiFileCodeResult;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author heyuan
 * @create 2025/9/4 11:33
 * @description 代码解析器，提供给不同静态方法解析不同类型的代码内容
 */
public class CodeParser {

    // 匹配各个类型代码的正则表达式
    private static final Pattern HTML_CODE_PATTERN = Pattern.compile("```html\\s*\\n([\\s\\S]*?)```", Pattern.CASE_INSENSITIVE);
    private static final Pattern CSS_CODE_PATTERN = Pattern.compile("```css\\s*\\n([\\s\\S]*?)```", Pattern.CASE_INSENSITIVE);
    private static final Pattern JS_CODE_PATTERN = Pattern.compile("```(?:js|javascript)\\s*\\n([\\s\\S]*?)```", Pattern.CASE_INSENSITIVE);

    /**
     * 解析 HTML 代码
     * @param content 待处理的内容
     * @return HTML 代码结果
     */
    public static HtmlCodeResult parseHtmlCode(String content) {
        HtmlCodeResult result = new HtmlCodeResult();
        // 提取 html 代码
        String htmlCode = extractCodeByPattern(content, HTML_CODE_PATTERN);
        if (StrUtil.isNotBlank(htmlCode)) {
            result.setHtmlCode(htmlCode.trim());
        } else {
            // 如果没有匹配到，就将整个内容作为 html 内容
            result.setHtmlCode(content.trim());
        }
        return result;
    }

    public static MultiFileCodeResult parseMultiFileCode(String content) {
        MultiFileCodeResult result = new MultiFileCodeResult();
        // 提取 html 、css 、js 代码
        String htmlCode = extractCodeByPattern(content, HTML_CODE_PATTERN);
        String cssCode = extractCodeByPattern(content, CSS_CODE_PATTERN);
        String jsCode = extractCodeByPattern(content, JS_CODE_PATTERN);
        if (StrUtil.isNotBlank(htmlCode)) {
            result.setHtmlCode(htmlCode.trim());
        }
        if (StrUtil.isNotBlank(cssCode)) {
            result.setCssCode(cssCode.trim());
        }
        if (StrUtil.isNotBlank(jsCode)) {
            result.setJavaScriptCode(jsCode.trim());
        }
        return result;
    }

    /**
     * 根据正则表达式提取代码
     *
     * @param content 待处理的内容
     * @param pattern 正则表达式
     * @return 提取的代码
     */
    private static String extractCodeByPattern(String content, Pattern pattern) {
        Matcher matcher = pattern.matcher(content);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }
}
