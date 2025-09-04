package top.ruanlitao.aicodegenerator.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.ruanlitao.aicodegenerator.common.R;
import top.ruanlitao.aicodegenerator.common.ResultUtil;

@RestController
@RequestMapping("/health")
public class HealthController {

    @GetMapping("/")
    public R<String> healthCheck() {
        return ResultUtil.success("ok");
    }
}
