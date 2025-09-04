package top.ruanlitao.aicodegenerator.ai;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import top.ruanlitao.aicodegenerator.ai.model.HtmlCodeResult;
import top.ruanlitao.aicodegenerator.ai.model.MultiFileCodeResult;
import top.ruanlitao.aicodegenerator.core.AiCodeGeneratorFacade;
import top.ruanlitao.aicodegenerator.enums.CodeGenTypeEnum;

import java.io.File;

/**
 * @author heyuan
 * @create 2025/9/3 17:20
 * @description
 */
@SpringBootTest
public class AiCodeGeneratorServiceTest {

    @Resource
    private AiCodeGeneratorService aiCodeGeneratorService;

    @Test
    void testGenerateHtmlCodeGen() {
        String userMessage = "做一个程序员鱼皮的工作记录小工具";
        HtmlCodeResult result = aiCodeGeneratorService.generateHtmlCode(userMessage);
        Assertions.assertNotNull(result);
    }

    @Test
    void testMultiFileCodeGen() {
        String userMessage = "做一个程序员鱼皮的工作记录小工具";
        MultiFileCodeResult result = aiCodeGeneratorService.generateMultiFileCode(userMessage);
        Assertions.assertNotNull(result);
    }
}
