package org.justing.commons.validation;

import org.hibernate.validator.internal.util.StringHelper;

import javax.validation.ConstraintDefinitionException;
import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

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
        options = new ArrayList<>(Arrays.asList(constraintAnnotation.options()));
        //将enumOptions合并到options中
        Class<?>[] enumOptions = constraintAnnotation.enumOptions();
        Stream.of(enumOptions).forEach(clazz -> {
            if (!clazz.isEnum() || !SelectionEnum.class.isAssignableFrom(clazz)) {
                throw new ConstraintDefinitionException("enumOptions配置必须是枚举类，且实现了SelectionEnum接口");
            }
            Stream.of(clazz.getEnumConstants()).forEach(enumConstant -> {
                SelectionEnum selectionEnum = (SelectionEnum) enumConstant;
                options.add(selectionEnum.code());
            });
        });
        mandatory = Arrays.asList(constraintAnnotation.mandatory());

        if (options.isEmpty()) {
            throw new ConstraintDefinitionException("options和enumOptions必须配置其中一项");
        }
        if (!options.containsAll(mandatory)) {
            throw new ConstraintDefinitionException("mandatory配置必须是options中的值");
        }
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (null == value || "".equals(value)) {
            return true;
        }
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
