package org.justing.commons.util;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.beanutils.PropertyUtils;
import org.justing.commons.enums.CommonCodeEnum;
import org.justing.commons.exception.CommonException;

import java.beans.PropertyDescriptor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class CollectionConverterUtil {

    /**
     * convert List<T> to List<V>
     */
    public static <T, V> List<V> copyProperties(List<T> source, Supplier<V> targetType) {
        List<V> target = new ArrayList<>();
        if (null == source) return target;
        source.forEach(value -> {
            V v = targetType.get();
            try {
                BeanUtils.copyProperties(v, value);
            } catch (IllegalAccessException | InvocationTargetException e) {
                throw new CommonException(e);
            }
            target.add(v);
        });
        return target;
    }

    /**
     * 集合拷贝
     *
     * @param specMapping 特定字段的映射，key为src的字段，value为dest的字段
     */
    public static <T, V> List<V> copyProperties(List<T> source, Supplier<V> targetType, Map<String, String> specMapping) {
        List<V> target = new ArrayList<>();
        if (null == source) return target;
        source.forEach(value -> {
            V v = targetType.get();
            try {
                BeanUtils.copyProperties(v, value);
                for (Map.Entry<String, String> entry : specMapping.entrySet()) {
                    Object valueOfMapKey = getValueByMapKey(value, entry.getKey());
                    setValueByMapValue(v, entry.getValue(), valueOfMapKey);
                }
            } catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
                throw new CommonException(e);
            }
            target.add(v);
        });
        return target;
    }

    private static <T> Object getValueByMapKey(T obj, String sourceFieldName) throws InvocationTargetException, IllegalAccessException, NoSuchMethodException {
        PropertyDescriptor propertyDescriptor = PropertyUtils.getPropertyDescriptor(obj, sourceFieldName);
        if (null == propertyDescriptor) {
            throw new CommonException(CommonCodeEnum.PARAM_ERROR);
        }
        Method readMethod = propertyDescriptor.getReadMethod();
        return readMethod.invoke(obj);
    }

    private static <V> void setValueByMapValue(V obj, String destFieldName, Object value) throws InvocationTargetException, IllegalAccessException, NoSuchMethodException {
        PropertyDescriptor propertyDescriptor = PropertyUtils.getPropertyDescriptor(obj, destFieldName);
        if (null == propertyDescriptor) {
            throw new CommonException(CommonCodeEnum.PARAM_ERROR);
        }
        Method writeMethod = propertyDescriptor.getWriteMethod();
        writeMethod.invoke(obj, value);
    }

}
