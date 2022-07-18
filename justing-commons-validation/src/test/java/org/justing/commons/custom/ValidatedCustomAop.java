package org.justing.commons.custom;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

/**
 * 此类演示了另一种配置方式
 *
 * @Author lzs
 * @Date 2022/4/6 10:01
 **/
@Aspect
@Component
public class ValidatedCustomAop {

    @Pointcut("execution(* org.justing.*.controller..*.*(..)) && @args(ValidatedCustom)")
    public void pointcut() {
    }

    @Before("pointcut()")
    public void doBefore(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        for (Object arg : args) {
            ValidatedHelper.validate(arg);
        }
    }
}
