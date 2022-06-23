package org.justing.commons.customvalidation;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

/**
 * @Author lzs
 * @Date 2022/4/6 10:01
 **/
@Slf4j
@Aspect
@Component
public class ValidatedCustomAop {

    @Pointcut("execution(* com.base.project.*.controller..*.*(..)) && @args(ValidatedCustom)")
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
