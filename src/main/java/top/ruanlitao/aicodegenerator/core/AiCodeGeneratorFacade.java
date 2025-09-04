package top.ruanlitao.aicodegenerator.core;

import cn.hutool.core.util.ObjUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import top.ruanlitao.aicodegenerator.ai.AiCodeGeneratorService;
import top.ruanlitao.aicodegenerator.ai.model.HtmlCodeResult;
import top.ruanlitao.aicodegenerator.ai.model.MultiFileCodeResult;
import top.ruanlitao.aicodegenerator.core.parser.CodeParserExecutor;
import top.ruanlitao.aicodegenerator.core.saver.CodeFileSaverExecutor;
import top.ruanlitao.aicodegenerator.enums.CodeGenTypeEnum;
import top.ruanlitao.aicodegenerator.exception.BusinessException;
import top.ruanlitao.aicodegenerator.exception.ErrorCode;

import java.io.File;

/**
 * @author heyuan
 * @create 2025/9/4 10:34
 * @description AI 代码生成器门面类，组合 生成 和 保存 功能
 */
@Slf4j
@Service
public class AiCodeGeneratorFacade {

    @Resource
    private AiCodeGeneratorService aiCodeGeneratorService;

    /**
     * 生成代码并保存（统一入口）
     *
     * @param userMessage     用户输入
     * @param codeGenTypeEnum 代码生成类型枚举
     * @return 保存结果后的目录文件
     */
    public File generateAndSaveCode(String userMessage, CodeGenTypeEnum codeGenTypeEnum) {
        if (ObjUtil.isNull(codeGenTypeEnum)) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "生成类型为空");
        }
        return switch (codeGenTypeEnum) {
            case HTML -> generateAndSaveHtmlCode(userMessage);
            case MULTI_FILE -> generateAndSaveMultiFileCode(userMessage);
            default -> {
                log.error("不支持的生成类型: {}", codeGenTypeEnum.getValue());
                throw new BusinessException(ErrorCode.PARAMS_ERROR, "不支持的生成类型: " + codeGenTypeEnum.getValue());
            }
        };
    }

    /**
     * 生成代码并保存（统一入口）（流式）
     *
     * @param userMessage     用户输入
     * @param codeGenTypeEnum 代码生成类型枚举
     * @return 保存结果后的目录文件
     */
    public Flux<String> generateAndSaveCodeStream(String userMessage, CodeGenTypeEnum codeGenTypeEnum) {
        if (ObjUtil.isNull(codeGenTypeEnum)) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "生成类型为空");
        }
        return switch (codeGenTypeEnum) {
            case HTML -> generateAndSaveHtmlCodeStream(userMessage);
            case MULTI_FILE -> generateAndSaveMultiFileCodeStream(userMessage);
            default -> {
                log.error("不支持的生成类型: {}", codeGenTypeEnum.getValue());
                throw new BusinessException(ErrorCode.PARAMS_ERROR, "不支持的生成类型: " + codeGenTypeEnum.getValue());
            }
        };
    }

    /**
     * 生成 HTML 代码并保存
     *
     * @param userMessage 用户输入
     * @return 保存结果后的目录文件
     */
    private File generateAndSaveHtmlCode(String userMessage) {
        HtmlCodeResult result = aiCodeGeneratorService.generateHtmlCode(userMessage);
        return CodeFileSaver.saveHtmlCodeResult(result);
    }

    /**
     * 生成多个文件代码并保存
     *
     * @param userMessage 用户输入
     * @return 保存结果后的目录文件
     */
    private File generateAndSaveMultiFileCode(String userMessage) {
        MultiFileCodeResult result = aiCodeGeneratorService.generateMultiFileCode(userMessage);
        return CodeFileSaver.saveMultiFileCodeResult(result);
    }

    /**
     * 生成 HTML 代码并保存（流式）
     *
     * @param userMessage 用户输入
     * @return HTML 代码
     */
    private Flux<String> generateAndSaveHtmlCodeStream(String userMessage) {
        Flux<String> resultFlux = aiCodeGeneratorService.generateHtmlCodeStream(userMessage);
        StringBuilder resultBuilder = new StringBuilder();
        return resultFlux
                // 拼接结果
                .doOnNext(chunk -> {
                    log.info("接收到数据: {}", chunk);
                    resultBuilder.append(chunk);
                })
                // 流式返回结束后保存代码
                .doOnComplete(() -> {
                    try {
                        log.info("接收到的数据拼接完毕 {}", resultBuilder);
                        // 解析结果
                        HtmlCodeResult htmlCodeResult = CodeParser.parseHtmlCode(resultBuilder.toString());
                        // 写入文件
                        File file = CodeFileSaver.saveHtmlCodeResult(htmlCodeResult);
                        log.info("保存成功，路径为: {}", file.getAbsolutePath());
                    } catch (Exception e) {
                        log.error("保存失败", e);
                    }
                });
    }

    /**
     * 生成多个文件代码并保存（流式）
     *
     * @param userMessage 用户输入
     * @return 保存结果后的目录文件
     */
    private Flux<String> generateAndSaveMultiFileCodeStream(String userMessage) {
        Flux<String> resultFlux = aiCodeGeneratorService.generateMultiFileCodeStream(userMessage);
        StringBuilder resultBuilder = new StringBuilder();
        return resultFlux
                // 拼接结果
                .doOnNext(chunk -> {
                    log.info("接收到数据: {}", chunk);
                    resultBuilder.append(chunk);
                })
                // 流式返回结束后保存代码
                .doOnComplete(() -> {
                    try {
                        log.info("接收到的数据拼接完毕\n{}", resultBuilder);
                        // 解析结果
                        MultiFileCodeResult multiFileCodeResult = CodeParser.parseMultiFileCode(resultBuilder.toString());
                        // 写入文件
                        File file = CodeFileSaver.saveMultiFileCodeResult(multiFileCodeResult);
                        log.info("保存成功，路径为: {}", file.getAbsolutePath());
                    } catch (Exception e) {
                        log.error("保存失败", e);
                    }
                });
    }

    /**
     * 生成代码并保存（统一入口）
     *
     * @param userMessage     用户输入
     * @param codeGenTypeEnum 代码生成类型枚举
     * @return 保存结果后的目录文件
     */
    public File generateAndSaveCodeV2(String userMessage, CodeGenTypeEnum codeGenTypeEnum) {
        if (ObjUtil.isNull(codeGenTypeEnum)) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "生成类型为空");
        }
        return switch (codeGenTypeEnum) {
            case HTML -> {
                HtmlCodeResult htmlCodeResult = aiCodeGeneratorService.generateHtmlCode(userMessage);
                yield CodeFileSaverExecutor.executeCodeFileSave(htmlCodeResult, codeGenTypeEnum);
            }
            case MULTI_FILE -> {
                MultiFileCodeResult multiFileCodeResult = aiCodeGeneratorService.generateMultiFileCode(userMessage);
                yield CodeFileSaverExecutor.executeCodeFileSave(multiFileCodeResult, codeGenTypeEnum);
            }
            default -> {
                log.error("不支持的生成类型: {}", codeGenTypeEnum.getValue());
                throw new BusinessException(ErrorCode.PARAMS_ERROR, "不支持的生成类型: " + codeGenTypeEnum.getValue());
            }
        };
    }

    /**
     * 生成代码并保存（统一入口）（流式）
     *
     * @param userMessage     用户输入
     * @param codeGenTypeEnum 代码生成类型枚举
     * @return 保存结果后的目录文件
     */
    public Flux<String> generateAndSaveCodeStreamV2(String userMessage, CodeGenTypeEnum codeGenTypeEnum) {
        if (ObjUtil.isNull(codeGenTypeEnum)) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "生成类型为空");
        }
        return switch (codeGenTypeEnum) {
            case HTML -> {
                Flux<String> resultFlux = aiCodeGeneratorService.generateHtmlCodeStream(userMessage);
                yield processCodeStream(resultFlux, codeGenTypeEnum);
            }
            case MULTI_FILE -> {
                Flux<String> resultFlux = aiCodeGeneratorService.generateMultiFileCodeStream(userMessage);
                yield processCodeStream(resultFlux, codeGenTypeEnum);
            }
            default -> {
                log.error("不支持的生成类型: {}", codeGenTypeEnum.getValue());
                throw new BusinessException(ErrorCode.PARAMS_ERROR, "不支持的生成类型: " + codeGenTypeEnum.getValue());
            }
        };
    }

    /**
     * 处理代码流
     *
     * @param codeStream      代码流
     * @param codeGenTypeEnum 代码生成类型枚举
     * @return 处理后的代码流
     */
    private Flux<String> processCodeStream(Flux<String> codeStream, CodeGenTypeEnum codeGenTypeEnum) {
        StringBuilder resultBuilder = new StringBuilder();
        return codeStream
                // 拼接结果
                .doOnNext(chunk -> {
                    log.info("接收到数据: {}", chunk);
                    resultBuilder.append(chunk);
                })
                // 流式返回结束后保存代码
                .doOnComplete(() -> {
                    try {
                        log.info("接收到的数据拼接完毕 {}", resultBuilder);
                        // 解析结果
                        Object codeResult = CodeParserExecutor.executeCodeParse(resultBuilder.toString(), codeGenTypeEnum);
                        // 写入文件
                        File file = CodeFileSaverExecutor.executeCodeFileSave(codeResult, codeGenTypeEnum);
                        log.info("保存成功，路径为: {}", file.getAbsolutePath());
                    } catch (Exception e) {
                        log.error("保存失败", e);
                    }
                });
    }
}
