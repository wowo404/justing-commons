package org.justing.commons.configuration;

import lombok.RequiredArgsConstructor;
import org.springframework.aop.aspectj.AspectJExpressionPointcutAdvisor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @Author lzs
 * @Date 2022/7/18 9:15
 **/
@RequiredArgsConstructor
@Configuration
public class ValidatedCustomConfiguration {

    private final ValidatedCustomProperties properties;

    @Bean
    @ConditionalOnProperty(prefix = "validation.custom", name = "expression")
    public AspectJExpressionPointcutAdvisor aspectJExpressionPointcutAdvisor() {
        AspectJExpressionPointcutAdvisor advisor = new AspectJExpressionPointcutAdvisor();
        advisor.setExpression(properties.getExpression() + " && @args(org.justing.commons.custom.ValidatedCustom)");
        advisor.setAdvice(new ValidatedCustomInterceptor());
        return advisor;
    }

}
