package org.justing.commons.validation;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.*;

/**
 * 姓名校验
 * 支持输入英文字母、汉字和全角“·”，可输入2-40个字符，例：张三/Julian/拖拉夫斯基·列宁/John·Williams
 * @author liuzhsh
 */
@Constraint(validatedBy = {PersonNameValidator.class})
@Documented
@Target({ElementType.ANNOTATION_TYPE,ElementType.METHOD,ElementType.FIELD,ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface PersonName {

	String message() default "姓名的格式：支持输入英文字母、汉字和全角“·”，可输入2-40个字符，例：张三/Julian/拖拉夫斯基·列宁/John·Williams";

	Class<?>[] groups() default { };

	Class<? extends Payload>[] payload() default { };

    PersonNameType type() default PersonNameType.ALL;

    enum PersonNameType {
        CHINESE,ENGLISH,ALL
    }

}
