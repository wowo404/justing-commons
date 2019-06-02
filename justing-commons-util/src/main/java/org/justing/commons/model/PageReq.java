package org.justing.commons.model;

import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * 分页查询公共req
 *
 * @author liuzhangsheng
 * @create 2019/4/1
 */
@Getter
@Setter
public class PageReq {
    public static final int DEFAULT_PAGE_NUM = 1;
    public static final int DEFAULT_PAGE_SIZE = 10;

    @ApiModelProperty("页号")
    private int pageNum = DEFAULT_PAGE_NUM;
    @ApiModelProperty("每页数量")
    private int pageSize = DEFAULT_PAGE_SIZE;
}
