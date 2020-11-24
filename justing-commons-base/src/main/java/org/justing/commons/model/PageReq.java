package org.justing.commons.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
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

    /**
     * 页码
     */
    @JsonIgnore
    private int pageNum = DEFAULT_PAGE_NUM;
    /**
     * 每页数据量
     */
    @JsonIgnore
    private int pageSize = DEFAULT_PAGE_SIZE;
}
