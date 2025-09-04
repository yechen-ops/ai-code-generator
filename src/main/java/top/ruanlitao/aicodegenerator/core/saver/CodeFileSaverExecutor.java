package top.ruanlitao.aicodegenerator.core.saver;

import lombok.extern.slf4j.Slf4j;
import top.ruanlitao.aicodegenerator.ai.model.HtmlCodeResult;
import top.ruanlitao.aicodegenerator.ai.model.MultiFileCodeResult;
import top.ruanlitao.aicodegenerator.enums.CodeGenTypeEnum;
import top.ruanlitao.aicodegenerator.exception.BusinessException;
import top.ruanlitao.aicodegenerator.exception.ErrorCode;

import java.io.File;

/**
 * @author heyuan
 * @create 2025/9/4 15:12
 * @description 代码文件保存执行器
 */
@Slf4j
public class CodeFileSaverExecutor {

    private static final HtmlCodeFileSaver HTML_CODE_FILE_SAVER = new HtmlCodeFileSaver();
    private static final MultiFileCodeFileSaver MULTI_FILE_CODE_FILE_SAVER = new MultiFileCodeFileSaver();

    /**
     * 执行代码文件保存
     *
     * @param codeResult      代码生成结果
     * @param codeGenTypeEnum 代码生成类型枚举
     * @return 保存结果后的目录文件
     */
    public static File executeCodeFileSave(Object codeResult, CodeGenTypeEnum codeGenTypeEnum) {
        return switch (codeGenTypeEnum) {
            case HTML -> HTML_CODE_FILE_SAVER.saveCode((HtmlCodeResult) codeResult);
            case MULTI_FILE -> MULTI_FILE_CODE_FILE_SAVER.saveCode((MultiFileCodeResult) codeResult);
            default -> {
                log.error("不支持的生成类型: {}", codeGenTypeEnum.getValue());
                throw new BusinessException(ErrorCode.PARAMS_ERROR, "不支持的生成类型: " + codeGenTypeEnum.getValue());
            }
        };
    }
}
