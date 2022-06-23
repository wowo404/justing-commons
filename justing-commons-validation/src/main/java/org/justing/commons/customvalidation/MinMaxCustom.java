package org.justing.commons.customvalidation;

import java.lang.annotation.*;

import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * 最大值最小值，只支持数字类型的字段，short，int，long，float，double，BigInteger，BigDecimal
 */
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface MinMaxCustom {

    MinMaxInnerCustom[] list() default {};

    @Retention(RUNTIME)
    @Documented
    @interface MinMaxInnerCustom {
        String field();

        long min() default 0;

        long max() default Long.MAX_VALUE;

        String message() default "";
    }
}
