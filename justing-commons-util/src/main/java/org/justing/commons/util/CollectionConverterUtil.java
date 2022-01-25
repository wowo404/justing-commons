package org.justing.commons.util;

import org.apache.commons.beanutils.BeanUtils;
import org.justing.commons.exception.CommonException;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class CollectionConverterUtil {

    public static <T, V> List<V> copyProperties(List<T> source, Supplier<V> targetType) {
        List<V> target = new ArrayList<>();
        if (null == source) return target;
        source.forEach(value -> {
            try {
                V v = targetType.get();
                BeanUtils.copyProperties(v, value);
                target.add(v);
            } catch (IllegalAccessException | InvocationTargetException e) {
                e.printStackTrace();
                throw new CommonException(e);
            }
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
                    String pro = BeanUtils.getProperty(value, entry.getKey());
                    BeanUtils.setProperty(v, entry.getValue(), pro);
                }
            } catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
                e.printStackTrace();
                throw new CommonException(e);
            }
            target.add(v);
        });
        return target;
    }

}
