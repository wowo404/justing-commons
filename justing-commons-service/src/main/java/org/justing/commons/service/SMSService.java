package org.justing.commons.service;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomUtils;
import org.justing.commons.cache.redis.CommonRedisCode;
import org.justing.commons.cache.redis.CommonRedisHelper;
import org.justing.commons.enums.CommonCodeEnum;
import org.justing.commons.exception.CommonException;
import org.justing.commons.model.SMSReq;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

/**
 * 短信service
 *
 * @author liuzhangsheng
 * @create 2019/5/21
 */
@Slf4j
@Service
public class SMSService {

    @Autowired
    private CommonRedisHelper commonRedisHelper;
    @Autowired
    private RestTemplate restTemplate;

    @Value("${SMS.url}")
    private String url;
    @Value("${SMS.appId}")
    private Integer appId;
    @Value("${SMS.bizCode}")
    private String bizCode;
    @Value("${spring.profiles.active}")
    private String activeEnv;

    public String getCode(String mobile) {
        int code = RandomUtils.nextInt(100000, 999999);
        //调用短信通道
        try {
            if (!"dev".equals(activeEnv)) {
                sendMessage(url, mobile, String.valueOf(code));
            }
            commonRedisHelper.putCode(CommonRedisCode.CODE + mobile, String.valueOf(code));
        } catch (Exception e) {
            throw new CommonException(CommonCodeEnum.HTTP_REQUEST_ERROR, e);
        }
        return String.valueOf(code);
    }

    public String sendMessage(String url, String phone, String code) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(org.springframework.http.MediaType.APPLICATION_JSON_UTF8);

        SMSReq req = new SMSReq();
        req.setAppId(appId);
        req.setBizCode(bizCode);
        req.setPhone(phone);
        SMSReq.ReplaceParam replaceParam = new SMSReq.ReplaceParam();
        replaceParam.setVERIFYCODE(code);
        req.setReplaceParam(replaceParam);
        req.setType(1);
        HttpEntity<SMSReq> httpEntity = new HttpEntity<>(req, headers);

        return restTemplate.postForObject(url, httpEntity, String.class);
    }

}
