package org.justing.commons.custom;

import java.lang.annotation.*;

/**
 * 自定义的校验注解
 */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface ValidatedCustom {
}
