package org.justing.commons.custom;

import java.lang.annotation.*;

/**
 * @Author lzs
 * @Date 2022/4/8 10:27
 **/
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface NotEmptyCustom {
    /**
     * 指定校验的字段名
     *
     * @return
     */
    String[] fields() default {};

    String message() default "";
}
