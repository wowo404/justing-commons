package org.justing.commons.validation;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.util.regex.Pattern;

/**
 * 校验器
 * @author liuzhsh
 */
public class ContactValidator implements ConstraintValidator<Contact, String> {

	private static String DEFAULT_MOBILE_PREFIX = "13|14|15|16|17|18|19";
	private String mobilePrefix;
	private Contact.ContactType contactType;
	private boolean allowMultiple;
	
	@Override
	public void initialize(Contact constraintAnnotation) {
		mobilePrefix = constraintAnnotation.mobilePrefix();
		if ("".equals(mobilePrefix)) {
			mobilePrefix = DEFAULT_MOBILE_PREFIX;
		}
		contactType = constraintAnnotation.contactType();
		allowMultiple = constraintAnnotation.allowMultiple();
	}

	@Override
	public boolean isValid(String value, ConstraintValidatorContext context) {
		if (null == value || "".equals(value)) {
			return true;
		}
		String reg = "";
		if(contactType.compareTo(Contact.ContactType.ALL) == 0){
			reg = "^(\\d{3,5})-(\\d{7,8})$|^(" + mobilePrefix + ")[0-9]{9}$|^(400)-(\\d{3})-(\\d{4})$";
		} else if(contactType.compareTo(Contact.ContactType.MOBILE) == 0){
			reg = "^(" + mobilePrefix + ")[0-9]{9}$";
		} else if(contactType.compareTo(Contact.ContactType.PHONE400) == 0){
			reg = "^(400)-(\\d{3})-(\\d{4})$";
		} else if(contactType.compareTo(Contact.ContactType.TELEPHONE) == 0){
			reg = "^(\\d{3,5})-(\\d{7,8})$";
		}
		Pattern pattern = Pattern.compile(reg);
		if(allowMultiple){
			String[] arr = value.split(",");
			for (String s : arr) {
				boolean flag = pattern.matcher(s).matches();
				if(!flag){
					return false;
				}
			}
			return true;
		} else {
			return pattern.matcher(value).matches();
		}
	}

}
