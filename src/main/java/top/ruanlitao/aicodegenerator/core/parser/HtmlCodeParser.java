package top.ruanlitao.aicodegenerator.core.parser;

import cn.hutool.core.util.StrUtil;
import top.ruanlitao.aicodegenerator.ai.model.HtmlCodeResult;
import top.ruanlitao.aicodegenerator.utils.PatternUtil;

import java.util.regex.Pattern;

/**
 * @author heyuan
 * @create 2025/9/4 14:31
 * @description 单 HTML 代码解析器
 */
public class HtmlCodeParser implements CodeParser<HtmlCodeResult> {

    // HTML 代码正则
    private static final Pattern HTML_CODE_PATTERN = Pattern.compile("```html\\s*\\n([\\s\\S]*?)```", Pattern.CASE_INSENSITIVE);

    @Override
    public HtmlCodeResult parseCode(String content) {
        HtmlCodeResult result = new HtmlCodeResult();
        // 提取 html 代码
        String htmlCode = PatternUtil.extractCodeByPattern(content, HTML_CODE_PATTERN);
        if (StrUtil.isNotBlank(htmlCode)) {
            result.setHtmlCode(htmlCode.trim());
        } else {
            // 如果没有匹配到，就将整个内容作为 html 内容
            result.setHtmlCode(content.trim());
        }
        return result;
    }
}
