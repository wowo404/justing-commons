package org.justing.commons.util;

import junit.framework.TestCase;
import org.justing.commons.util.model.Destination;
import org.justing.commons.util.model.Source;

import java.util.HashMap;
import java.util.Map;

public class BeanMapTransferUtilTest extends TestCase {

    public void testMapToBean() {
        Map<String, Object> map = new HashMap<>();
        map.put("name", "abc");
        map.put("age", 11);
        Destination dest = BeanMapTransferUtil.mapToBean(map, Destination::new);
        System.out.println(dest);
    }

    public void testBeanToMap() {
        Source source = new Source();
        source.setName("abc");
        source.setMyAge(22);
        Map<String, Object> map = BeanMapTransferUtil.beanToMap(source);
        System.out.println(map);
    }
}