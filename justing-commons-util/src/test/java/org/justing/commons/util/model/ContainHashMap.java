package org.justing.commons.util.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;
import java.util.Map;

/**
 * @author lzs
 * @Date 2024/1/3 11:06
 **/
@Data
public class ContainHashMap {
    private String a;
    @JsonUnwrapped
    private NestedObject nestedObject;
    @JsonIgnore
    private Map<String, String> additional = new HashMap<>();

    @JsonAnyGetter
    public Map<String, String> any(){
        return this.additional;
    }

    @AllArgsConstructor
    @Getter
    @Setter
    public static class NestedObject{
        private String k;
        private String g;
    }
}
