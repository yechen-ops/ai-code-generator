package top.ruanlitao.aicodegenerator.core.parser;

import cn.hutool.core.util.StrUtil;
import top.ruanlitao.aicodegenerator.ai.model.MultiFileCodeResult;
import top.ruanlitao.aicodegenerator.utils.PatternUtil;

import java.util.regex.Pattern;

/**
 * @author heyuan
 * @create 2025/9/4 14:31
 * @description 多文件代码解析器
 */
public class MultiFileCodeParser implements CodeParser<MultiFileCodeResult> {

    private static final Pattern HTML_CODE_PATTERN = Pattern.compile("```html\\s*\\n([\\s\\S]*?)```", Pattern.CASE_INSENSITIVE);
    private static final Pattern CSS_CODE_PATTERN = Pattern.compile("```css\\s*\\n([\\s\\S]*?)```", Pattern.CASE_INSENSITIVE);
    private static final Pattern JS_CODE_PATTERN = Pattern.compile("```(?:js|javascript)\\s*\\n([\\s\\S]*?)```", Pattern.CASE_INSENSITIVE);

    @Override
    public MultiFileCodeResult parseCode(String content) {
        MultiFileCodeResult result = new MultiFileCodeResult();
        // 提取 html 、css 、js 代码
        String htmlCode = PatternUtil.extractCodeByPattern(content, HTML_CODE_PATTERN);
        String cssCode = PatternUtil.extractCodeByPattern(content, CSS_CODE_PATTERN);
        String jsCode = PatternUtil.extractCodeByPattern(content, JS_CODE_PATTERN);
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
}
