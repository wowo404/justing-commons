package org.justing.commons.util.model;

import lombok.Data;

/**
 * 欢拓云公共返回信息
 * @param <T>
 */
@Data
public class TalkfunResp<T> {
    private Integer code;
    private String msg;
    private Integer total;
    private T data;
}
