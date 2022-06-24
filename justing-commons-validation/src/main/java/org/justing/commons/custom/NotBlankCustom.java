package org.justing.commons.custom;

import java.lang.annotation.*;

/**
 * 非空
 * blank的定义参考hutool中StrUtils.isNotBlank中的定义
 */
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface NotBlankCustom {
    String[] fields();
    String message() default "";
}
