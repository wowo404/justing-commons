package org.justing.commons.customvalidation;

import java.lang.annotation.*;

import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * 长度，只支持string类型
 */
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface LengthCustom {

    LengthInnerCustom[] list() default {};

    @Retention(RUNTIME)
    @Documented
    @interface LengthInnerCustom {
        String field();

        int min() default 0;

        int max() default Integer.MAX_VALUE;

        String message() default "";
    }
}
