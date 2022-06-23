package org.justing.commons.util;

import org.justing.commons.enums.CommonCodeEnum;
import org.justing.commons.exception.CommonException;
import org.springframework.beans.BeanUtils;

import java.beans.PropertyDescriptor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class CollectionConverterUtil {

    public static <T, V> List<V> copyProperties(List<T> source, Supplier<V> targetType) {
        List<V> target = new ArrayList<>();
        if (null == source) return target;
        source.forEach(value -> {
            V v = targetType.get();
            BeanUtils.copyProperties(value, v);
            target.add(v);
        });
        return target;
    }

    /**
     * 集合拷贝
     *
     * @param source
     * @param targetType
     * @param specField  特定字段的设置，key为src的字段，value为dest的字段
     * @param <T>
     * @param <V>
     * @return
     */
    public static <T, V> List<V> copyProperties(List<T> source, Supplier<V> targetType, Map<String, String> specField) {
        List<V> target = new ArrayList<>();
        if (null == source) return target;
        source.forEach(value -> {
            V v = targetType.get();
            try {
                BeanUtils.copyProperties(v, value);
                for (Map.Entry<String, String> entry : specField.entrySet()) {
                    Object valueOfMapKey = getValueOfMapKey(value, entry.getKey());
                    setValueOfMapValue(v, entry.getValue(), valueOfMapKey);
                }
            } catch (IllegalAccessException | InvocationTargetException e) {
                e.printStackTrace();
                throw new CommonException(e);
            }
            target.add(v);
        });
        return target;
    }

    private static <T> Object getValueOfMapKey(T value, String sourceFieldName) throws InvocationTargetException, IllegalAccessException {
        PropertyDescriptor propertyDescriptor = BeanUtils.getPropertyDescriptor(value.getClass(), sourceFieldName);
        if (null == propertyDescriptor) {
            throw new CommonException(CommonCodeEnum.PARAM_ERROR);
        }
        Method readMethod = propertyDescriptor.getReadMethod();
        return readMethod.invoke(value);
    }

    private static <V> void setValueOfMapValue(V v, String destFieldName, Object value) throws InvocationTargetException, IllegalAccessException {
        PropertyDescriptor propertyDescriptor = BeanUtils.getPropertyDescriptor(v.getClass(), destFieldName);
        if (null == propertyDescriptor) {
            throw new CommonException(CommonCodeEnum.PARAM_ERROR);
        }
        Method writeMethod = propertyDescriptor.getWriteMethod();
        writeMethod.invoke(v, value);
    }

}
