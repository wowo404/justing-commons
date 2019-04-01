package org.justing.commons.model;

import org.justing.commons.enums.CommonBizCodeEnum;

import java.io.Serializable;

/**
 * 通用返回类
 */
public class BizResult<T> implements Serializable {

    private String respCode;
    private String respDesc;
    private T respData;

    public static <T> BizResult<T> newInstance() {
        return newInstance(CommonBizCodeEnum.SUCCESS, null);
    }

    public static <T> BizResult<T> newInstance(T t) {
        return newInstance(CommonBizCodeEnum.SUCCESS, t);
    }

    public static <T> BizResult<T> newInstance(CommonBizCodeEnum bizStatusEnum) {
        return new BizResult<>(bizStatusEnum.code, bizStatusEnum.info, null);
    }

    public static <T> BizResult<T> newInstance(CommonBizCodeEnum bizStatusEnum, T t) {
        return new BizResult<>(bizStatusEnum.code, bizStatusEnum.info, t);
    }

    public static <T> BizResult<T> newInstance(String respCode, String respDesc) {
        return new BizResult<>(respCode, respDesc, null);
    }

    public static <T> BizResult<T> newInstance(String respCode, String respDesc, T respData) {
        return new BizResult<>(respCode, respDesc, respData);
    }

    private BizResult() {
    }

    private BizResult(String respCode, String respDesc) {
        this.respCode = respCode;
        this.respDesc = respDesc;
    }

    private BizResult(String respCode, String respDesc, T respData) {
        this.respCode = respCode;
        this.respDesc = respDesc;
        this.respData = respData;
    }

    public static <T> BizResult<T> SUCCESS() {
        return SUCCESS(CommonBizCodeEnum.SUCCESS);
    }

    public static <T> BizResult<T> SUCCESS(CommonBizCodeEnum bizStatusEnum) {
        return new BizResult<>(bizStatusEnum.code, bizStatusEnum.info);
    }

    public static <T> BizResult<T> SUCCESS(T t) {
        return new BizResult<>(CommonBizCodeEnum.SUCCESS.code, CommonBizCodeEnum.SUCCESS.info, t);
    }

    public static <T> BizResult<T> FAIL() {
        return FAIL(CommonBizCodeEnum.SYSTEM_ERROR);
    }

    public static <T> BizResult<T> FAIL(CommonBizCodeEnum bizStatusEnum) {
        return new BizResult<>(bizStatusEnum.code, bizStatusEnum.info);
    }

    public static <T> BizResult<T> FAIL(String respCode, String respDesc) {
        return new BizResult<>(respCode, respDesc);
    }

}
