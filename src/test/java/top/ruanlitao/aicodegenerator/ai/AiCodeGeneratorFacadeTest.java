package top.ruanlitao.aicodegenerator.ai;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Flux;
import top.ruanlitao.aicodegenerator.core.AiCodeGeneratorFacade;
import top.ruanlitao.aicodegenerator.enums.CodeGenTypeEnum;

import java.io.File;
import java.util.List;

/**
 * @author heyuan
 * @create 2025/9/4 10:45
 * @description
 */
@SpringBootTest
public class AiCodeGeneratorFacadeTest {

    @Resource
    private AiCodeGeneratorFacade aiCodeGeneratorFacade;

    @Test
    void testCodeGenAndSave() {
        File file = aiCodeGeneratorFacade.generateAndSaveCode("做一个程序员鱼皮的工作记录小工具", CodeGenTypeEnum.HTML);
        Assertions.assertNotNull(file);
    }

    @Test
    void generateAndSaveCodeStream() {
        Flux<String> codeStream = aiCodeGeneratorFacade.generateAndSaveCodeStream("任务记录网站", CodeGenTypeEnum.MULTI_FILE);
        // 阻塞等待所有数据收集完成
        List<String> result = codeStream.collectList().block();
        // 验证结果
        Assertions.assertNotNull(result);
        String completeContent = String.join("", result);
        Assertions.assertNotNull(completeContent);
    }

    @Test
    void testCodeGenAndSaveV2() {
        File file = aiCodeGeneratorFacade.generateAndSaveCodeV2("做一个程序员鱼皮的工作记录小工具", CodeGenTypeEnum.HTML);
        Assertions.assertNotNull(file);
    }

    @Test
    void generateAndSaveCodeStreamV2() {
        Flux<String> codeStream = aiCodeGeneratorFacade.generateAndSaveCodeStreamV2("任务记录网站", CodeGenTypeEnum.MULTI_FILE);
        // 阻塞等待所有数据收集完成
        List<String> result = codeStream.collectList().block();
        // 验证结果
        Assertions.assertNotNull(result);
        String completeContent = String.join("", result);
        Assertions.assertNotNull(completeContent);
    }

}
