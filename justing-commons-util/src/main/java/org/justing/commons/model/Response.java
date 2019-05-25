package org.justing.commons.model;

import org.justing.commons.enums.CommonCodeEnum;
import org.justing.commons.exception.CodeEnum;

import java.io.Serializable;

/**
 * 通用返回类
 */
public class Response<T> implements Serializable {

    private String code;
    private String msg;
    private T data;

    private Response() {
    }

    private Response(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    private Response(String code, String msg, T data) {
        this(code, msg);
        this.data = data;
    }

    public static <T> Response<T> SUCCESS() {
        return SUCCESS(CommonCodeEnum.SUCCESS);
    }

    public static <T> Response<T> SUCCESS(CodeEnum codeEnum) {
        return new Response<>(codeEnum.getCode(), codeEnum.getMsg());
    }

    public static <T> Response<T> SUCCESS(T t) {
        return new Response<>(CommonCodeEnum.SUCCESS.code, CommonCodeEnum.SUCCESS.msg, t);
    }

    public static <T> Response<T> FAIL() {
        return FAIL(CommonCodeEnum.SYSTEM_ERROR);
    }

    public static <T> Response<T> FAIL(CodeEnum codeEnum, Object... args) {
        String msg = codeEnum.getMsg();
        if (null != args) {
            msg =  String.format(codeEnum.getMsg(), args);
        }
        return new Response<>(codeEnum.getCode(), msg);
    }

}
