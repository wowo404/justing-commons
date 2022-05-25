package org.justing.commons.validation;

import org.hibernate.validator.internal.util.StringHelper;

import javax.validation.ConstraintDefinitionException;
import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.util.Arrays;
import java.util.List;

/**
 * @Author lzs
 * @Date 2022/5/24 16:56
 **/
public class SelectionValidator implements ConstraintValidator<Selection, String> {

    private String separator;
    private List<String> options;
    private List<String> mandatory;

    @Override
    public void initialize(Selection constraintAnnotation) {
        separator = constraintAnnotation.separator();
        options = Arrays.asList(constraintAnnotation.options());
        mandatory = Arrays.asList(constraintAnnotation.mandatory());
        if (!options.containsAll(mandatory)) {
            throw new ConstraintDefinitionException("mandatory配置必须是options中的值");
        }
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        String[] values;
        if (!StringHelper.isNullOrEmptyString(separator)) {
            values = value.split(separator);
        } else {
            values = new String[]{value};
        }
        //先检查mandatory
        if (mandatory.size() > 0) {
            boolean containsAll = Arrays.asList(values).containsAll(mandatory);
            if (!containsAll) {
                return false;
            }
        }
        for (String oneValue : values) {
            if (!options.contains(oneValue)) {
                return false;
            }
        }
        return true;
    }

}
