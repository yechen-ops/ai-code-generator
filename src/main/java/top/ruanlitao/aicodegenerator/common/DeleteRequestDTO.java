package top.ruanlitao.aicodegenerator.common;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author heyuan
 * @create 2025/8/28 15:21
 * @description 删除请求相关参数 DTO
 */
@Data
public class DeleteRequestDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    private Long id;

}

