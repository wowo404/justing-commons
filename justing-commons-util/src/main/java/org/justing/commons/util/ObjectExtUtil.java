package org.justing.commons.util;

/**
 * object相关的util
 */
public class ObjectExtUtil {

    public static boolean isBasicDataType(Class clazz) {
        return clazz.equals(Integer.class) ||
                clazz.equals(int.class) ||
                clazz.equals(Byte.class) ||
                clazz.equals(byte.class) ||
                clazz.equals(Long.class) ||
                clazz.equals(long.class) ||
                clazz.equals(Double.class) ||
                clazz.equals(double.class) ||
                clazz.equals(Float.class) ||
                clazz.equals(float.class) ||
                clazz.equals(Character.class) ||
                clazz.equals(char.class) ||
                clazz.equals(Short.class) ||
                clazz.equals(short.class) ||
                clazz.equals(Boolean.class) ||
                clazz.equals(boolean.class) ||
                clazz.equals(String.class);
    }

    public static Object transferStringToBasicDataType(String value, Class<?> clazz) {
        if (clazz.equals(String.class)) {
            return value;
        }
        if (clazz.equals(Integer.class) || clazz.equals(int.class)) {
            return Integer.valueOf(value);
        }
        if (clazz.equals(Byte.class) || clazz.equals(byte.class)) {
            return Byte.valueOf(value);
        }
        if (clazz.equals(Long.class) || clazz.equals(long.class)) {
            return Long.valueOf(value);
        }
        if (clazz.equals(Double.class) || clazz.equals(double.class)) {
            return Double.valueOf(value);
        }
        if (clazz.equals(Float.class) || clazz.equals(float.class)) {
            return Float.valueOf(value);
        }
        if (clazz.equals(Character.class) || clazz.equals(char.class)) {
            return value.toCharArray();
        }
        if (clazz.equals(Short.class) || clazz.equals(short.class)) {
            return Short.valueOf(value);
        }
        if (clazz.equals(Boolean.class) || clazz.equals(boolean.class)) {
            return Boolean.valueOf(value);
        }
        return value;
    }

}
