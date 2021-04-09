package org.justing.commons.util.model;

import lombok.Data;

import java.util.List;

@Data
public class AppConfigResp {

    /**
     * 客服信息
     */
    private List<CustomerInfo> customerInfo;

    @Data
    public static class CustomerInfo{
        /**
         * 手机号
         */
        private String phone;
        /**
         * 姓名
         */
        private String name;
    }

}
