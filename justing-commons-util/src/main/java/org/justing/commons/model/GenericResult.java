package org.justing.commons.model;

import org.justing.commons.enums.CommonBizCodeEnum;

import java.io.Serializable;

/**
 * WARN:因为枚举类不能扩展的原因，如果正式项目中要用，则把此类、GenericException类、GenericResult类拷贝出去再用
 * 分别重命名为：BizCodeEnum,BizException,BizResult
 *
 * 通用返回类
 */
public class GenericResult<T> implements Serializable {

    private String respCode;
    private String respDesc;
    private T respData;

    public static <T> GenericResult<T> newInstance() {
        return newInstance(CommonBizCodeEnum.SUCCESS, null);
    }

    public static <T> GenericResult<T> newInstance(T t) {
        return newInstance(CommonBizCodeEnum.SUCCESS, t);
    }

    public static <T> GenericResult<T> newInstance(CommonBizCodeEnum bizStatusEnum) {
        return new GenericResult<>(bizStatusEnum.code, bizStatusEnum.info, null);
    }

    public static <T> GenericResult<T> newInstance(CommonBizCodeEnum bizStatusEnum, T t) {
        return new GenericResult<>(bizStatusEnum.code, bizStatusEnum.info, t);
    }

    public static <T> GenericResult<T> newInstance(String respCode, String respDesc) {
        return new GenericResult<>(respCode, respDesc, null);
    }

    public static <T> GenericResult<T> newInstance(String respCode, String respDesc, T respData) {
        return new GenericResult<>(respCode, respDesc, respData);
    }

    private GenericResult() {
    }

    private GenericResult(String respCode, String respDesc) {
        this.respCode = respCode;
        this.respDesc = respDesc;
    }

    private GenericResult(String respCode, String respDesc, T respData) {
        this.respCode = respCode;
        this.respDesc = respDesc;
        this.respData = respData;
    }

    public static <T> GenericResult<T> SUCCESS() {
        return SUCCESS(CommonBizCodeEnum.SUCCESS);
    }

    public static <T> GenericResult<T> SUCCESS(CommonBizCodeEnum bizStatusEnum) {
        return new GenericResult<>(bizStatusEnum.code, bizStatusEnum.info);
    }

    public static <T> GenericResult<T> SUCCESS(T t) {
        return new GenericResult<>(CommonBizCodeEnum.SUCCESS.code, CommonBizCodeEnum.SUCCESS.info, t);
    }

    public static <T> GenericResult<T> FAIL() {
        return FAIL(CommonBizCodeEnum.SYSTEM_ERROR);
    }

    public static <T> GenericResult<T> FAIL(CommonBizCodeEnum bizStatusEnum) {
        return new GenericResult<>(bizStatusEnum.code, bizStatusEnum.info);
    }

    public static <T> GenericResult<T> FAIL(String respCode, String respDesc) {
        return new GenericResult<>(respCode, respDesc);
    }

}
