package top.ruanlitao.aicodegenerator.core.saver;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import top.ruanlitao.aicodegenerator.enums.CodeGenTypeEnum;
import top.ruanlitao.aicodegenerator.exception.BusinessException;
import top.ruanlitao.aicodegenerator.exception.ErrorCode;

import java.io.File;
import java.nio.charset.StandardCharsets;

/**
 * @author heyuan
 * @create 2025/9/4 14:43
 * @description 抽象代码文件保存器 - 模板方式模式
 */
public abstract class CodeFileSaverTemplate<T> {

    // 文件保存根目录
    protected static final String FILE_SAVE_ROOT_DIR = System.getProperty("user.dir") + "/temp/code_output";

    /**
     * 保存代码到文件
     *
     * @param code 代码
     * @return 保存结果后的目录文件
     */
    public final File saveCode(T code) {
        // 1. 验证输入
        validateInput(code);
        // 2. 构建唯一的保存目录
        String uniqueFileDir = buildUniqueFileDir();
        // 3. 保存代码至文件
        saveFile(code, uniqueFileDir);
        // 4. 返回目录文件对象
        return new File(uniqueFileDir);
    }

    /**
     * 验证输入（可由子类覆盖）
     *
     * @param code 输入
     */
    protected void validateInput(T code) {
        if (ObjUtil.isNull(code)) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "代码结果对象不能为空");
        }
    }

    /**
     * 构建唯一文件路径（可由子类覆盖）
     *
     * @return 文件路径
     */
    protected String buildUniqueFileDir() {
        String bizType = getBizType().getText();
        String uniqueFileName = StrUtil.format("{}_{}", bizType, IdUtil.getSnowflakeNextIdStr());
        String uniqueFileDir = FILE_SAVE_ROOT_DIR + File.separator + uniqueFileName;
        FileUtil.mkdir(uniqueFileDir);
        return uniqueFileDir;
    }

    /**
     * 写入单个文件
     *
     * @param dirPath  目录
     * @param fileName 文件名
     * @param content  文件内容
     */
    protected static void writeToFile(String dirPath, String fileName, String content) {
        if (StrUtil.isAllNotBlank(dirPath, fileName, content)) {
            String filePath = dirPath + File.separator + fileName;
            FileUtil.writeString(content, filePath, StandardCharsets.UTF_8);
        }
    }

    /**
     * 获取业务类型（需由子类实现）
     *
     * @return 业务类型
     */
    protected abstract CodeGenTypeEnum getBizType();

    /**
     * 保存文件
     *
     * @param code          代码
     * @param uniqueFileDir 唯一文件路径
     */
    protected abstract void saveFile(T code, String uniqueFileDir);
}
