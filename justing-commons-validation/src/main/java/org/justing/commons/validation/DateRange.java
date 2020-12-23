package org.justing.commons.validation;

/**
 * 日期范围
 */
public @interface DateRange {
    /**
     * 日期格式，如：yyyy-MM-dd HH:mm:ss
     * @return
     */
    String pattern();
    String min() default "";
    String max() default "";
}
