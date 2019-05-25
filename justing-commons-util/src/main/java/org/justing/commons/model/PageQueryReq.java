package org.justing.commons.model;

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
public class PageQueryReq {
    public static final int DETFAULT_PAGE_NUM = 1;
    public static final int DEFAULT_PAGE_SIZE = 10;

    private Integer pageNum = DETFAULT_PAGE_NUM;
    private Integer pageSize = DEFAULT_PAGE_SIZE;
}
