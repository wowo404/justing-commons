package org.justing.commons.validation;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.util.regex.Pattern;

/**
 * 校验器
 * @author liuzhsh
 */
public class PersonNameValidator implements ConstraintValidator<PersonName, String> {

	private String reg = "^[\u4e00-\u9fa5]{2,40}$|^([\u4e00-\u9fa5]{1,20}(?:·[\u4e00-\u9fa5]{1,20})*){2,40}$|^[a-zA-z]{2,40}$|^([a-zA-z]{1,20}(?:·[a-zA-z]{1,20})*){2,40}$";

	@Override
	public void initialize(PersonName constraintAnnotation) {
		
	}

	@Override
	public boolean isValid(String value, ConstraintValidatorContext context) {
		if (null == value || "".equals(value)) {
			return true;
		}
		Pattern pattern = Pattern.compile(reg);
		return pattern.matcher(value).matches();
	}

}
