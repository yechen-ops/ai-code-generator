package top.ruanlitao.aicodegenerator.core.saver;

import cn.hutool.core.util.StrUtil;
import top.ruanlitao.aicodegenerator.ai.model.HtmlCodeResult;
import top.ruanlitao.aicodegenerator.ai.model.MultiFileCodeResult;
import top.ruanlitao.aicodegenerator.enums.CodeGenTypeEnum;
import top.ruanlitao.aicodegenerator.exception.BusinessException;
import top.ruanlitao.aicodegenerator.exception.ErrorCode;

/**
 * @author heyuan
 * @create 2025/9/4 15:10
 * @description 多文件代码保存器
 */
public class MultiFileCodeFileSaver extends CodeFileSaverTemplate<MultiFileCodeResult> {

    @Override
    protected CodeGenTypeEnum getBizType() {
        return CodeGenTypeEnum.MULTI_FILE;
    }

    @Override
    protected void saveFile(MultiFileCodeResult code, String uniqueFileDir) {
        writeToFile(uniqueFileDir, "index.html", code.getHtmlCode());
        writeToFile(uniqueFileDir, "style.css", code.getCssCode());
        writeToFile(uniqueFileDir, "script.js", code.getJavaScriptCode());
    }

    @Override
    protected void validateInput(MultiFileCodeResult code) {
        super.validateInput(code);
        if (StrUtil.isBlank(code.getHtmlCode())) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "HTML代码内容不能为空");
        }
    }
}
