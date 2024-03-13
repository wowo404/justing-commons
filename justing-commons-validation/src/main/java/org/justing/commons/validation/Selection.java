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

    /**
     * 字符串类型的选项，跟枚举类型可以一起合并使用
     * @return
     */
    String[] options() default {};

    /**
     * 枚举类型的选项，跟字符串类型可以一起合并使用
     * @return
     */
    Class<? extends SelectionEnum>[] enumOptions() default {};

    /**
     * 分隔符
     * @return
     */
    String separator() default "";

    /**
     * 强制选项，此数组中的元素必须被包含在options中
     * @return
     */
    String[] mandatory() default {};
}
