package org.justing.commons.exception;

import org.justing.commons.enums.CommonCodeEnum;

/**
 * WARN:如果正式项目中要用，则要扩展CodeEnum
 * <p>
 * 通用的exception
 **/
public class CommonException extends RuntimeException {

    private String code;

    public CommonException(CodeEnum codeEnum) {
        super(codeEnum.getMsg());
        this.code = codeEnum.getCode();
    }

    public CommonException(CodeEnum codeEnum, Object... args) {
        super(String.format(codeEnum.getMsg(), args));
        this.code = codeEnum.getCode();
    }

    public CommonException(CodeEnum codeEnum, Throwable cause) {
        super(codeEnum.getMsg(), cause);
        this.code = codeEnum.getCode();
    }

    public CommonException(Throwable cause, CodeEnum codeEnum, Object... args) {
        super(String.format(codeEnum.getMsg(), args), cause);
        this.code = codeEnum.getCode();
    }

    public CommonException(Throwable cause) {
        super(CommonCodeEnum.SYSTEM_ERROR.msg, cause);
        this.code = CommonCodeEnum.SYSTEM_ERROR.code;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
}
