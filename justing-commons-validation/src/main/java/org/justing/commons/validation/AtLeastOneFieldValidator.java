package org.justing.commons.validation;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import javax.validation.constraintvalidation.SupportedValidationTarget;
import javax.validation.constraintvalidation.ValidationTarget;

/**
 * @author lzs
 * @Date 2024/5/29 11:17
 **/
@SupportedValidationTarget({ValidationTarget.ANNOTATED_ELEMENT, ValidationTarget.PARAMETERS})
public class AtLeastOneFieldValidator implements ConstraintValidator<AtLeastOneField, Object[]> {

    @Override
    public boolean isValid(Object[] value, ConstraintValidatorContext context) {
        boolean haveValue = false;
        for (Object oneFieldValue : value) {
            haveValue |= (null != oneFieldValue && !"".equals(oneFieldValue));
        }
        return haveValue;
    }
}
