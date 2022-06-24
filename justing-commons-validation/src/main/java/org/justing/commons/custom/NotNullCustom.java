package org.justing.commons.custom;

import java.lang.annotation.*;

/**
 * 非null
 */
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface NotNullCustom {
    /**
     * 指定校验的字段名
     *
     * @return
     */
    String[] fields() default {};

    String message() default "";
}
