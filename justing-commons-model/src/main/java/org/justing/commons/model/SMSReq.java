package org.justing.commons.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * 发送短信req
 *
 * @author liuzhangsheng
 * @create 2019/6/21
 */
@Data
public class SMSReq {
    private Integer appId;
    private String bizCode;
    private String phone;
    private ReplaceParam replaceParam;
    private Integer type;

    @Data
    public static class ReplaceParam{
        @JsonProperty("VERIFYCODE")
        private String VERIFYCODE;
    }
}
