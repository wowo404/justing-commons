package org.justing.commons.validation;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.*;

/**
 * 将多个字段标记为一个组合，在这个组合中至少有一个字段有值（非null、非blank）
 * 比如：
 * <p>
 *
 * @AuLeastOneField private Long idOne;
 * @AuLeastOneField private String idTwo;
 * </p>
 * 如示例代码，idOne或idTwo两个字段中的其中一个必须有值
 **/
@Constraint(validatedBy = {AtLeastOneFieldValidator.class})
@Documented
@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface AtLeastOneField {
    String message() default "将多个字段标记为一个组合，在这个组合中至少有一个字段有值";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    boolean allowMultiple() default true;
}
