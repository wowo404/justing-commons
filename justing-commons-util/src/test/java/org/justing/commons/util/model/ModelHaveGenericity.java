package org.justing.commons.util.model;

import lombok.Data;

@Data
public class ModelHaveGenericity<T> {
    private Integer code;
    private T data;
}
