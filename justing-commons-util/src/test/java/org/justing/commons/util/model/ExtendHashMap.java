package org.justing.commons.util.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.HashMap;

/**
 * @author lzs
 * @Date 2024/1/3 10:52
 **/
@Data
public class ExtendHashMap extends HashMap<String, String> {
    @JsonFormat(shape = JsonFormat.Shape.OBJECT)
    private String a;
    private String b;
}
