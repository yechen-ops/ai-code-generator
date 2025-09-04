package top.ruanlitao.aicodegenerator.model.dto.user;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author heyuan
 * @create 2025/9/3 16:28
 * @description 用户登录请求
 */
@Data
public class UserLoginRequestDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 3191241716373120793L;

    /**
     * 账号
     */
    private String userAccount;

    /**
     * 密码
     */
    private String userPassword;
}

