package org.justing.commons.validation;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.*;

/**
 * 姓名校验
 * 支持输入英文字符、中文字符和全角“·”，最多可输入40个字符，例：张三/Julian/拖拉夫斯基·列宁/John·Williams
 * @author liuzhsh
 */
@Constraint(validatedBy = {PersonNameValidator.class})
@Documented
@Target({ElementType.ANNOTATION_TYPE,ElementType.METHOD,ElementType.FIELD,ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface PersonName {

	String message() default "请输入格式正确的姓名";

	Class<?>[] groups() default { };

	Class<? extends Payload>[] payload() default { };

    PersonNameType type() default PersonNameType.ALL;

    enum PersonNameType {
        CHINESE,ENGLISH,ALL
    }

}
