package org.justing.commons.util;

import org.junit.Test;
import org.justing.commons.util.model.CopySource;
import org.justing.commons.util.model.CopyTarget;
import org.springframework.beans.BeanUtils;

import java.util.ArrayList;
import java.util.List;

public class CollectionConverterUtilTest {

    @Test
    public void copyProperties() {
        CopySource copySource1 = new CopySource();
        copySource1.setName("1");

        CopySource copySource2 = new CopySource();
        copySource2.setName("2");

        List<CopySource> list = new ArrayList<>();
        list.add(copySource1);
        list.add(copySource2);
        List<CopyTarget> copyTargets = CollectionConverterUtil.copyProperties(list, CopyTarget::new);
        System.out.println(copyTargets);
    }

    @Test
    public void beanUtilsCopy(){
        CopySource copySource = new CopySource();
        CopyTarget copyTarget =  new CopyTarget();
        copyTarget.setName("a");

        BeanUtils.copyProperties(copySource, copyTarget);

        System.out.println(copyTarget);
    }
}