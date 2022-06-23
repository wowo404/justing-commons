package org.justing.commons.customvalidation;

import java.lang.annotation.*;

import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * 正则，只支持string类型字段
 */
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface PatternCustom {

    PatternInnerCustom[] list() default {};

    @Retention(RUNTIME)
    @Documented
    @interface PatternInnerCustom {
        String field();

        String regExp();

        String message() default "";
    }
}
