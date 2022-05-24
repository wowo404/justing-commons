package org.justing.commons.validation;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.*;

/**
 * 指定选项
 */
@Constraint(validatedBy = {SelectionValidator.class})
@Documented
@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface Selection {
    String message() default "该字段的值只能是指定选项中的一个或多个";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    String[] options();

    String separator() default "";
}
