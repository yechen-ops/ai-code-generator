package top.ruanlitao.aicodegenerator.core;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import top.ruanlitao.aicodegenerator.ai.model.HtmlCodeResult;
import top.ruanlitao.aicodegenerator.ai.model.MultiFileCodeResult;
import top.ruanlitao.aicodegenerator.enums.CodeGenTypeEnum;

import java.io.File;
import java.nio.charset.StandardCharsets;

/**
 * @author heyuan
 * @create 2025/9/4 10:01
 * @description 文件保存
 */
public class CodeFileSaver {

    // 文件保存根目录
    private static final String FILE_SAVE_ROOT_DIR = System.getProperty("user.dir") + "/temp/code_output";

    /**
     * 保存 HTML 代码生成结果
     *
     * @param result HTML 代码生成结果
     * @return 保存结果后的目录文件
     */
    public static File saveHtmlCodeResult(HtmlCodeResult result) {
        String baseDirPath = buildUniqueFileDir(CodeGenTypeEnum.HTML.getText());
        writeToFile(baseDirPath, "index.html", result.getHtmlCode());
        return new File(baseDirPath);
    }

    /**
     * 保存多文件代码生成结果
     *
     * @param result 多文件代码生成结果
     * @return 保存结果后的目录文件
     */
    public static File saveMultiFileCodeResult(MultiFileCodeResult result) {
        String baseDirPath = buildUniqueFileDir(CodeGenTypeEnum.MULTI_FILE.getText());
        writeToFile(baseDirPath, "index.html", result.getHtmlCode());
        writeToFile(baseDirPath, "style.css", result.getCssCode());
        writeToFile(baseDirPath, "script.js", result.getJavaScriptCode());
        return new File(baseDirPath);
    }

    /**
     * 构建唯一文件路径
     *
     * @param bizType 业务类型 @see top.ruanlitao.aicodegenerator.enums.CodeGenTypeEnum@value
     * @return 文件路径
     */
    private static String buildUniqueFileDir(String bizType) {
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
    private static void writeToFile(String dirPath, String fileName, String content) {
        String filePath = dirPath + File.separator + fileName;
        FileUtil.writeString(content, filePath, StandardCharsets.UTF_8);
    }
}
