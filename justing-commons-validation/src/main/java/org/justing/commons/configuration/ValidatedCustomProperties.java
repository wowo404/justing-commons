package org.justing.commons.configuration;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * @Author lzs
 * @Date 2022/7/18 9:16
 **/
@Configuration
@ConfigurationProperties(prefix = "validation.custom")
@Data
public class ValidatedCustomProperties {
    private String expression;
}
