package org.justing.commons.model;

import lombok.Getter;
import lombok.Setter;
import org.justing.commons.enums.CommonCodeEnum;
import org.justing.commons.exception.CodeEnum;

import java.io.Serializable;

/**
 * 通用返回类
 */
@Getter
@Setter
public class Response<T> implements Serializable {

    /**
     * 返回码
     */
    private String code;
    /**
     * 返回信息
     */
    private String msg;
    /**
     * 返回数据
     */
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

    public static <T> Response<T> ok() {
        return ok(CommonCodeEnum.SUCCESS);
    }

    public static <T> Response<T> ok(CodeEnum codeEnum) {
        return new Response<>(codeEnum.getCode(), codeEnum.getMsg());
    }

    public static <T> Response<T> ok(T t) {
        return new Response<>(CommonCodeEnum.SUCCESS.code, CommonCodeEnum.SUCCESS.msg, t);
    }

    public static <T> Response<T> ok(CodeEnum codeEnum, T t) {
        return new Response<>(codeEnum.getCode(), codeEnum.getMsg(), t);
    }

    public static <T> Response<T> error() {
        return error(CommonCodeEnum.SYSTEM_ERROR);
    }

    public static <T> Response<T> serverError() {
        return error(CommonCodeEnum.SERVER_ERROR);
    }

    public static <T> Response<T> error(CodeEnum codeEnum, Object... args) {
        String msg = codeEnum.getMsg();
        if (null != args) {
            msg = String.format(codeEnum.getMsg(), args);
        }
        return new Response<>(codeEnum.getCode(), msg);
    }

    public static <T> Response<T> error(String code, String msg, Object... args) {
        if (null != args) {
            msg = String.format(msg, args);
        }
        return new Response<>(code, msg);
    }

    public boolean isOk() {
        return CommonCodeEnum.SUCCESS.code.equals(this.code);
    }

}
