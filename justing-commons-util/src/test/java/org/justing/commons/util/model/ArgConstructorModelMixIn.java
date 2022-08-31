package org.justing.commons.util.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * @Author lzs
 * @Date 2022/8/31 11:38
 **/
public abstract class ArgConstructorModelMixIn {
    ArgConstructorModelMixIn(@JsonProperty("id") Long id, @JsonProperty("name") String name) {

    }
}
