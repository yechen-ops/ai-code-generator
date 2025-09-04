package top.ruanlitao.aicodegenerator.ai.model;

import dev.langchain4j.model.output.structured.Description;
import lombok.Data;

/**
 * @author heyuan
 * @create 2025/9/4 09:37
 * @description 多文件代码生成结果
 */
@Description("生成多个代码文件（HTML+CSS+JavaScript）的结果")
@Data
public class MultiFileCodeResult {

    @Description("生成的 HTML 代码")
    private String htmlCode;

    @Description("生成的 CSS 样式代码")
    private String cssCode;

    @Description("生成的 JavaScript 代码")
    private String javaScriptCode;

    @Description("生成代码的描述")
    private String description;
}
