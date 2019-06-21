package org.justing.commons.web.controller;

import org.justing.commons.model.Response;
import org.justing.commons.service.SMSService;
import org.justing.commons.validation.Contact;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

/**
 * 短信controller
 *
 * @author liuzhangsheng
 * @create 2019/5/21
 */
@RequestMapping("sms")
@RestController
public class SMSController {

    @Autowired
    private SMSService smsService;
    @Value("${active.env}")
    private String activeEnv;

    @GetMapping("getCode/{mobile}")
    public Response getCode(@Valid @Contact(contactType = Contact.ContactType.MOBILE) @PathVariable("mobile") String mobile){
        String code = smsService.getCode(mobile);
        if ("dev".equals(activeEnv)) {
            return Response.ok(code);
        }
        return Response.ok();
    }

}
