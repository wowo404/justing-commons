package org.justing.commons.validation;

import javax.validation.ConstraintDeclarationException;
import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateRangeValidator implements ConstraintValidator<DateRange, Date> {

    private String pattern;
    private Date min;
    private Date max;

    @Override
    public void initialize(DateRange constraintAnnotation) {
        this.pattern = constraintAnnotation.pattern();
        SimpleDateFormat sdf = new SimpleDateFormat(pattern);
        try {
            if (!"".equals(constraintAnnotation.min())) {
                min = sdf.parse(constraintAnnotation.min());
            }
            if (!"".equals(constraintAnnotation.max())) {
                max = sdf.parse(constraintAnnotation.max());
            }
        } catch (ParseException e) {
            throw new ConstraintDeclarationException(e);
        }
        if (null == min && null == max) {
            throw new ConstraintDeclarationException("The DateRange annotation must have the value of either min or max");
        }
    }

    @Override
    public boolean isValid(Date value, ConstraintValidatorContext context) {
        if (null == value) {
            return true;
        }
        if (null != min) {
            if (value.compareTo(min) >= 0){
                return true;
            }
        }
        if (null != max) {
            if (value.compareTo(max) < 0){
                return true;
            }
        }
        return false;
    }
}
