package top.ruanlitao.aicodegenerator.core.parser;

import cn.hutool.core.util.ObjUtil;
import lombok.extern.slf4j.Slf4j;
import top.ruanlitao.aicodegenerator.ai.model.HtmlCodeResult;
import top.ruanlitao.aicodegenerator.ai.model.MultiFileCodeResult;
import top.ruanlitao.aicodegenerator.core.parser.CodeParser;
import top.ruanlitao.aicodegenerator.enums.CodeGenTypeEnum;
import top.ruanlitao.aicodegenerator.exception.BusinessException;
import top.ruanlitao.aicodegenerator.exception.ErrorCode;

/**
 * @author heyuan
 * @create 2025/9/4 14:30
 * @description 解析器执行器（根据代码生成类型执行相应的解析逻辑）
 */
@Slf4j
public class CodeParserExecutor {

    private static final CodeParser<HtmlCodeResult> HTML_CODE_PARSER = new HtmlCodeParser();
    private static final CodeParser<MultiFileCodeResult> MULTI_FILE_CODE_PARSER = new MultiFileCodeParser();

    public static Object executeCodeParse(String content, CodeGenTypeEnum codeGenTypeEnum) {
        if (ObjUtil.isNull(codeGenTypeEnum)) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "生成类型为空");
        }
        return switch (codeGenTypeEnum) {
            case HTML -> HTML_CODE_PARSER.parseCode(content);
            case MULTI_FILE -> MULTI_FILE_CODE_PARSER.parseCode(content);
            default -> {
                log.error("不支持的生成类型: {}", codeGenTypeEnum.getValue());
                throw new BusinessException(ErrorCode.PARAMS_ERROR, "不支持的生成类型: " + codeGenTypeEnum.getValue());
            }
        };
    }
}
