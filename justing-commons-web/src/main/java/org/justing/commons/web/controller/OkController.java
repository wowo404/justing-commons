package org.justing.commons.web.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author
 */
@RestController
public class OkController {

    /**
     * 监控检查
     * @return
     */
   @GetMapping("/ok")
    public String healthCheck() {
        return "smb-ap";
    }
}