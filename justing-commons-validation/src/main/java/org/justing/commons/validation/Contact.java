package org.justing.commons.validation;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.*;

/**
 * 联系方式校验
 *
 * @author liuzhsh
 */
@Constraint(validatedBy = {ContactValidator.class})
@Documented
@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface Contact {

    String message() default "请输入格式正确的联系方式";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    ContactType contactType() default ContactType.ALL;

    String mobilePrefix() default "";

    boolean allowMultiple() default true;

    enum ContactType {
        MOBILE,
        TELEPHONE,
        PHONE400,
        ALL
    }

}
