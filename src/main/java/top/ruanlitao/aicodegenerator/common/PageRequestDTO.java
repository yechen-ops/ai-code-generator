package top.ruanlitao.aicodegenerator.common;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author heyuan
 * @create 2025/8/28 15:19
 * @description 分页请求相关参数 DTO
 */
@Data
public class PageRequestDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 当前页号
     */
    private int pageNum = 1;

    /**
     * 页面大小
     */
    private int pageSize = 10;

    /**
     * 排序字段
     */
    private String sortField;

    /**
     * 排序顺序（默认降序）
     */
    private String sortOrder = "descend";
}

