package org.justing.commons.util;

import org.apache.commons.beanutils.BeanUtils;
import org.justing.commons.exception.CommonException;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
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

}
