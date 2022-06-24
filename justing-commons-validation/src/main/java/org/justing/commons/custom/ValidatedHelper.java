package org.justing.commons.custom;

import lombok.extern.slf4j.Slf4j;
import org.justing.commons.exception.CommonException;

import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collection;

import static org.justing.commons.enums.CommonCodeEnum.*;

/**
 * 将校验相关逻辑提取出来，方便在其他地方调用
 *
 * @Author lzs
 * @Date 2022/4/9 15:59
 **/
@Slf4j
public class ValidatedHelper {

    public static void validate(Object arg) {
        if (!arg.getClass().isAnnotationPresent(ValidatedCustom.class)) {
            return;
        }
        checkNotBlank(arg);
        checkNotNull(arg);
        checkLength(arg);
        checkPattern(arg);
        checkMinMax(arg);
        checkNotEmpty(arg);
    }

    private static void checkNotEmpty(Object arg) {
        NotEmptyCustom notEmptyCustom = arg.getClass().getDeclaredAnnotation(NotEmptyCustom.class);
        if (null == notEmptyCustom) {
            return;
        }
        String[] fields = notEmptyCustom.fields();
        for (String field : fields) {
            Object value = getValue(field, arg);
            if (null == value) {
                throwNotEmptyError(field, notEmptyCustom);
            }
            if (value instanceof Array) {
                Object[] arrays = (Object[]) value;
                if (arrays.length == 0) {
                    throwNotEmptyError(field, notEmptyCustom);
                }
            }
            if (value instanceof Collection) {
                Collection<Object> collection = (Collection<Object>) value;
                if (collection.isEmpty()) {
                    throwNotEmptyError(field, notEmptyCustom);
                }
            }
        }
    }

    private static void throwNotEmptyError(String field, NotEmptyCustom notEmptyCustom) {
        if ("".equals(notEmptyCustom.message())) {
            throw new CommonException(FIELD_CAN_NOT_EMPTY, field);
        } else {
            throw new CommonException(PARAM_ERROR_WITH_ARGS, notEmptyCustom.message());
        }
    }

    private static void checkMinMax(Object arg) {
        MinMaxCustom minMaxCustom = arg.getClass().getDeclaredAnnotation(MinMaxCustom.class);
        if (null == minMaxCustom) {
            return;
        }
        MinMaxCustom.MinMaxInnerCustom[] list = minMaxCustom.list();
        for (MinMaxCustom.MinMaxInnerCustom custom : list) {
            Object value = getValue(custom.field(), arg);
            if (null == value) {
                return;
            }
            BigDecimal decimalValue = parseValue(value);
            BigInteger intValue = parseIntValue(value);
            if (null == decimalValue && null == intValue) {
                throw new CommonException(MIN_MAX_CUSTOM_ANNOTATION_ERROR);
            }
            if (null != decimalValue) {
                if (decimalValue.compareTo(BigDecimal.valueOf(custom.min())) < 0
                        || decimalValue.compareTo(BigDecimal.valueOf(custom.max())) > 0) {
                    if ("".equals(custom.message())) {
                        throw new CommonException(FIELD_VALUE_RANGE_ERROR, custom.field(), custom.min(), custom.max());
                    } else {
                        throw new CommonException(PARAM_ERROR_WITH_ARGS, custom.message());
                    }
                }
            }
            if (null != intValue) {
                if (intValue.compareTo(BigInteger.valueOf(custom.min())) < 0
                        || intValue.compareTo(BigInteger.valueOf(custom.max())) > 0) {
                    if ("".equals(custom.message())) {
                        throw new CommonException(FIELD_VALUE_RANGE_ERROR, custom.field(), custom.min(), custom.max());
                    } else {
                        throw new CommonException(PARAM_ERROR_WITH_ARGS, custom.message());
                    }
                }
            }
        }
    }

    private static BigInteger parseIntValue(Object value) {
        if (value instanceof Short) {
            return BigInteger.valueOf((Short) value);
        } else if (value instanceof Integer) {
            return BigInteger.valueOf((Integer) value);
        } else if (value instanceof Long) {
            return BigInteger.valueOf((Long) value);
        } else if (value instanceof BigInteger) {
            return (BigInteger) value;
        } else {
            return null;
        }
    }

    private static BigDecimal parseValue(Object value) {
        if (value instanceof Float) {
            return BigDecimal.valueOf((Float) value);
        } else if (value instanceof Double) {
            return BigDecimal.valueOf((Double) value);
        } else if (value instanceof BigDecimal) {
            return (BigDecimal) value;
        } else {
            return null;
        }
    }

    private static void checkPattern(Object arg) {
        PatternCustom patternCustom = arg.getClass().getDeclaredAnnotation(PatternCustom.class);
        if (null == patternCustom) {
            return;
        }
        PatternCustom.PatternInnerCustom[] list = patternCustom.list();
        for (PatternCustom.PatternInnerCustom custom : list) {
            Object value = getValue(custom.field(), arg);
            if (null != value && !"".equals(value)) {
                if (!String.valueOf(value).matches(custom.regExp())) {
                    if ("".equals(custom.message())) {
                        throw new CommonException(FIELD_VALUE_MISMATCH_RULE, custom.field());
                    } else {
                        throw new CommonException(PARAM_ERROR_WITH_ARGS, custom.message());
                    }
                }
            }
        }
    }

    private static void checkLength(Object arg) {
        LengthCustom lengthCustom = arg.getClass().getDeclaredAnnotation(LengthCustom.class);
        if (null == lengthCustom) {
            return;
        }
        LengthCustom.LengthInnerCustom[] list = lengthCustom.list();
        for (LengthCustom.LengthInnerCustom custom : list) {
            Object value = getValue(custom.field(), arg);
            if (null != value && !"".equals(value)) {
                if (String.valueOf(value).length() < custom.min() || String.valueOf(value).length() > custom.max()) {
                    if ("".equals(custom.message())) {
                        throw new CommonException(FIELD_VALUE_RANGE_ERROR, custom.field(), custom.min(), custom.max());
                    } else {
                        throw new CommonException(PARAM_ERROR_WITH_ARGS, custom.message());
                    }
                }
            }
        }
    }

    private static void checkNotNull(Object arg) {
        NotNullCustom notNullCustom = arg.getClass().getDeclaredAnnotation(NotNullCustom.class);
        if (null == notNullCustom) {
            return;
        }
        String[] fields = notNullCustom.fields();
        for (String field : fields) {
            Object value = getValue(field, arg);
            if (null == value) {
                if ("".equals(notNullCustom.message())) {
                    throw new CommonException(FIELD_CAN_NOT_EMPTY, field);
                } else {
                    throw new CommonException(PARAM_ERROR_WITH_ARGS, notNullCustom.message());
                }
            }
        }
    }

    private static void checkNotBlank(Object arg) {
        NotBlankCustom notBlankCustom = arg.getClass().getDeclaredAnnotation(NotBlankCustom.class);
        if (null == notBlankCustom) {
            return;
        }
        String[] fields = notBlankCustom.fields();
        for (String field : fields) {
            Object value = getValue(field, arg);
            if (null == value || "".equals(value)) {
                if ("".equals(notBlankCustom.message())) {
                    throw new CommonException(FIELD_CAN_NOT_EMPTY, field);
                } else {
                    throw new CommonException(PARAM_ERROR_WITH_ARGS, notBlankCustom.message());
                }
            }
        }
    }

    private static Object getValue(String field, Object arg) {
        Method getMethod = getGetMethod(field, arg.getClass());
        try {
            return getMethod.invoke(arg);
        } catch (IllegalAccessException | InvocationTargetException e) {
            e.printStackTrace();
            throw new CommonException(FAILURE_GET_FILED_VALUE, field);
        }
    }

    private static Method getGetMethod(String field, Class<?> clazz) {
        String getMethodName = "get" + field.substring(0, 1).toUpperCase() + field.substring(1);
        try {
            return clazz.getMethod(getMethodName);
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
            throw new CommonException(FAILURE_PARSE_GET_METHOD, field);
        }
    }

}
