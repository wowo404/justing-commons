package org.justing.commons.util;

import org.springframework.beans.BeanUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class CollectionConverterUtil {

    public static <T, V> List<V> copyProperties(List<T> source, Supplier<V> targetType) {
        List<V> target = new ArrayList<>();
        if (null == source) return target;
        source.forEach(value -> {
            V v = targetType.get();
            BeanUtils.copyProperties(v, value);
            target.add(v);
        });
        return target;
    }

}
