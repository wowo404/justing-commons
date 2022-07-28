package org.justing.commons.exception;

import org.justing.commons.enums.CommonCodeEnum;

/**
 * WARN:如果正式项目中要用，则要扩展CodeEnum
 * <p>
 * 通用的exception
 **/
public class CommonException extends RuntimeException {

    private CodeEnum codeEnum;

    public CommonException(CodeEnum codeEnum) {
        super(codeEnum.getMsg());
        this.codeEnum = codeEnum;
    }

    public CommonException(CodeEnum codeEnum, Object... args) {
        super(String.format(codeEnum.getMsg(), args));
        this.codeEnum = codeEnum;
    }

    public CommonException(CodeEnum codeEnum, Throwable cause) {
        super(codeEnum.getMsg(), cause);
        this.codeEnum = codeEnum;
    }

    public CommonException(Throwable cause, CodeEnum codeEnum, Object... args) {
        super(String.format(codeEnum.getMsg(), args), cause);
        this.codeEnum = codeEnum;
    }

    public CommonException(Throwable cause) {
        super(CommonCodeEnum.SYSTEM_ERROR.msg, cause);
        this.codeEnum = CommonCodeEnum.SYSTEM_ERROR;
    }

    public CodeEnum getCodeEnum() {
        return codeEnum;
    }
}
