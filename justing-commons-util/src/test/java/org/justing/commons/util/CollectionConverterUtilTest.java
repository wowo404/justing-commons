package org.justing.commons.util;

import org.apache.commons.beanutils.BeanUtils;
import org.junit.Test;
import org.justing.commons.util.model.CopySource;
import org.justing.commons.util.model.CopyTarget;
import org.justing.commons.util.model.Destination;
import org.justing.commons.util.model.Source;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CollectionConverterUtilTest {

    @Test
    public void testCopyProperties() {
        Source source1 = new Source();
        source1.setName("a");
        source1.setMyAge(11);

        Source source2 = new Source();
        source2.setName("b");
        source2.setMyAge(22);

        List<Source> list = new ArrayList<>();
        list.add(source1);
        list.add(source2);
        List<Destination> destinations = CollectionConverterUtil.copyProperties(list, Destination::new);
        System.out.println(destinations);
    }

    @Test
    public void copyProperties() {
        Source source1 = new Source();
        source1.setName("a");
        source1.setMyAge(11);

        Source source2 = new Source();
        source2.setName("b");
        source2.setMyAge(22);

        List<Source> list = new ArrayList<>();
        list.add(source1);
        list.add(source2);

        Map<String, String> specField = new HashMap<>();
        specField.put("myAge", "age");
        List<Destination> destinations = CollectionConverterUtil.copyProperties(list, Destination::new, specField);
        System.out.println(destinations);
    }

    @Test
    public void beanUtilsCopy() throws InvocationTargetException, IllegalAccessException {
        CopySource copySource = new CopySource();
        CopyTarget copyTarget = new CopyTarget();
        copyTarget.setName("a");

        BeanUtils.copyProperties(copyTarget, copySource);

        System.out.println(copyTarget);
    }
}