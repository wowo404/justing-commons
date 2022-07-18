package org.justing.commons.configuration;

import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;
import org.justing.commons.custom.ValidatedHelper;

/**
 * 自定义校验方式的环绕通知
 *
 * @Author lzs
 * @Date 2022/7/18 9:29
 **/
public class ValidatedCustomInterceptor implements MethodInterceptor {
    /**
     * 此校验只用到了前置通知
     *
     * @param invocation
     * @return
     * @throws Throwable
     */
    @Override
    public Object invoke(MethodInvocation invocation) throws Throwable {
        Object[] args = invocation.getArguments();
        for (Object arg : args) {
            ValidatedHelper.validate(arg);
        }
        return invocation.proceed();
    }
}
