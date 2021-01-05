package org.justing.commons.validation;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.*;

/**
 * 日期范围
 */
@Constraint(validatedBy = {DateRangeValidator.class})
@Documented
@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface DateRange {
    String message() default "请输入正确的日期范围";

    Class<?>[] groups() default { };

    Class<? extends Payload>[] payload() default { };

    /**
     * 日期格式，如：yyyy-MM-dd HH:mm:ss
     *
     * @return
     */
    String pattern();

    String min() default "";

    String max() default "";
}
