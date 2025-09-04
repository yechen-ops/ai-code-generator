package top.ruanlitao.aicodegenerator.ai;

import dev.langchain4j.service.SystemMessage;
import reactor.core.publisher.Flux;
import top.ruanlitao.aicodegenerator.ai.model.HtmlCodeResult;
import top.ruanlitao.aicodegenerator.ai.model.MultiFileCodeResult;

/**
 * @author heyuan
 * @create 2025/9/3 17:06
 * @description 智能代码生成器服务 接口
 */
public interface AiCodeGeneratorService {

    /**
     * 生成单个的 HTML 代码
     *
     * @param userMessage 用户消息
     * @return 生成的代码
     */
    @SystemMessage(fromResource = "prompt/codegen-html-system-prompt.txt")
    HtmlCodeResult generateHtmlCode(String userMessage);

    /**
     * 生成多个文件（HTML + JS + CSS）的代码
     *
     * @param userMessage 用户消息
     * @return 生成的代码
     */
    @SystemMessage(fromResource = "prompt/codegen-multi-file-system-prompt.txt")
    MultiFileCodeResult generateMultiFileCode(String userMessage);

    /**
     * 生成单个的 HTML 代码（流式）
     *
     * @param userMessage 用户消息
     * @return 生成的代码
     */
    @SystemMessage(fromResource = "prompt/codegen-html-system-prompt.txt")
    Flux<String> generateHtmlCodeStream(String userMessage);

    /**
     * 生成多个文件（HTML + JS + CSS）的代码（流式）
     *
     * @param userMessage 用户消息
     * @return 生成的代码
     */
    @SystemMessage(fromResource = "prompt/codegen-multi-file-system-prompt.txt")
    Flux<String> generateMultiFileCodeStream(String userMessage);

}

