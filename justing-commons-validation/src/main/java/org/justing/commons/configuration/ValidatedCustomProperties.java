package org.justing.commons.configuration;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @Author lzs
 * @Date 2022/7/18 9:16
 **/
@Component
@ConfigurationProperties(prefix = "validation.custom")
@Data
public class ValidatedCustomProperties {
    private String expression;
}
