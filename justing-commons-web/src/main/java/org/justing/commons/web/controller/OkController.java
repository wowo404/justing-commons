package org.justing.commons.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * @author
 */
@Controller
public class OkController {

    /**
     * 监控检查
     *
     * @return
     */
    @ResponseBody
    @GetMapping("/ok")
    public String healthCheck() {
        return "ok";
    }
}