package org.justing.commons.exception;

import org.justing.commons.enums.CommonBizCodeEnum;

/**
 * WARN:因为枚举类不能扩展的原因，如果正式项目中要用，则把此类、GenericException类、GenericResult类拷贝出去再用
 * 分别重命名为：BizCodeEnum,BizException,BizResult
 *
 * 通用的exception
 **/
public class GenericException extends RuntimeException {

    private String code;
    private String info;

    public GenericException(){
        super();
    }

    public GenericException(String code, String info) {
        super(info);
        this.code = code;
        this.info = info;
    }

    public GenericException(String code, String info, Object ... args){
        super(String.format(info, args));
        this.code = code;
        this.info = String.format(info, args);
    }

    public GenericException(String code, String info, Throwable cause){
        super(info, cause);
        this.code = code;
        this.info = info;
    }

    public GenericException(CommonBizCodeEnum commonBizCodeEnum){
        super(commonBizCodeEnum.info);
        this.code = commonBizCodeEnum.code;
        this.info = commonBizCodeEnum.info;
    }

    public GenericException(Throwable cause) {
        super(cause);
        this.code = CommonBizCodeEnum.SYSTEM_ERROR.code;
        this.info = CommonBizCodeEnum.SYSTEM_ERROR.info;
    }

}
