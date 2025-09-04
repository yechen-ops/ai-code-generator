package top.ruanlitao.aicodegenerator.core.saver;

import cn.hutool.core.util.StrUtil;
import top.ruanlitao.aicodegenerator.ai.model.HtmlCodeResult;
import top.ruanlitao.aicodegenerator.enums.CodeGenTypeEnum;
import top.ruanlitao.aicodegenerator.exception.BusinessException;
import top.ruanlitao.aicodegenerator.exception.ErrorCode;

/**
 * @author heyuan
 * @create 2025/9/4 15:03
 * @description html代码保存器
 */
public class HtmlCodeFileSaver extends CodeFileSaverTemplate<HtmlCodeResult> {

    @Override
    protected CodeGenTypeEnum getBizType() {
        return CodeGenTypeEnum.HTML;
    }

    @Override
    protected void saveFile(HtmlCodeResult code, String uniqueFileDir) {
        writeToFile(uniqueFileDir, "index.html", code.getHtmlCode());
    }

    @Override
    protected void validateInput(HtmlCodeResult code) {
        super.validateInput(code);
        if (StrUtil.isBlank(code.getHtmlCode())) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "HTML代码内容不能为空");
        }
    }
}
