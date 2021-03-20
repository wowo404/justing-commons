package org.justing.commons.web.controller;

import org.justing.commons.model.Response;
import org.justing.commons.service.SMSService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * 短信controller
 *
 * @author liuzhangsheng
 * @create 2019/5/21
 */
@RequestMapping("sms")
@Controller
public class SMSController {

    @Autowired
    private SMSService smsService;
    @Value("${spring.profiles.active}")
    private String activeEnv;

    @ResponseBody
    @GetMapping("getCode/{mobile}")
    public Response getCode(@PathVariable("mobile") String mobile){
        String code = smsService.getCode(mobile);
        if ("dev".equals(activeEnv)) {
            return Response.ok(code);
        }
        return Response.ok();
    }

}
