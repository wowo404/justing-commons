package org.justing.commons.util;

import com.fasterxml.jackson.core.type.TypeReference;
import org.junit.Test;
import org.justing.commons.util.model.CopySource;
import org.justing.commons.util.model.ModelHaveGenericity;

import java.lang.reflect.Type;

import static org.junit.Assert.*;

public class JacksonUtilTest {

    @Test
    public void stringToObject() {
        CopySource copySource = new CopySource();
        copySource.setName("a");

        ModelHaveGenericity<CopySource> model = new ModelHaveGenericity<>();
        model.setCode(1);
        model.setData(copySource);

        String string = JacksonUtil.objectToString(model);

        ModelHaveGenericity<CopySource> object = JacksonUtil.stringToObject(string,
                new TypeReference<ModelHaveGenericity<CopySource>>() {});
        System.out.println(object);
    }
}