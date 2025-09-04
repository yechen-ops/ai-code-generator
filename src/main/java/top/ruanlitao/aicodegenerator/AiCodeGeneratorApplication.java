package top.ruanlitao.aicodegenerator;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

// 设置 exposeProxy = true，就可以在类中获取本类被代理后的对象，避免在类内调用方法时无法走代理对象，获取代理对象的方法：AopContext.currentProxy()
@EnableAspectJAutoProxy(exposeProxy = true)
@MapperScan("top.ruanlitao.aicodegenerator.mapper")
@SpringBootApplication
public class AiCodeGeneratorApplication {

    public static void main(String[] args) {
        SpringApplication.run(AiCodeGeneratorApplication.class, args);
    }

}
