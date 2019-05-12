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

    public static final int DEFAULT_PAGE_SIZE = 10;

    private Integer pageNum;
    private Integer pageSize = DEFAULT_PAGE_SIZE;
}
