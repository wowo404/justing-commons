package org.justing.commons.enums;

import org.justing.commons.exception.CodeEnum;

/**
 * WARN:如果正式项目中要用，则要扩展CodeEnum
 *
 * 通用的错误信息enum，以00开头，扩展的enum则以其他数字开头
 *
 * @author liuzhangsheng
 * @create 2019/4/1
 */
public enum CommonCodeEnum implements CodeEnum {
    SUCCESS("000000", "成功"),
    SYSTEM_ERROR("000001", "操作失败"),
    UNKNOWN_RESULT("000002", "操作结果未知"),
    SIGN_ERROR("000003", "签名错误"),
    CAN_NOT_SIGN_ERROR("000004", "因未知原因导致签名失败"),
    REQUEST_PARAMETER_ERROR("000005", "请求参数缺失"),
    PARAM_MISSING("000006", "参数缺少"),
    PARAM_ERROR("000007", "参数错误"),
    PARAMETER_ERROR("000008", "报文参数不正确"),
    DATA_STATUS_ERROR("000009", "数据状态错误"),
    OTHER_ERROR("000010", "其它错误"),
    BIZ_ERROR("000011", "业务错误"),
    BIZ_WARN("000012", "业务警告"),
    TOKEN_ERROR("000013", "token错误"),
    TOKEN_OVER_LIMIT("000014", "token调用次数超限"),
    INTERFACE_INVOKE_OVER_LIMIT("000015", "接口调用次数超限"),
    INTERFACE_OVERTIME("000016", "请求接口时间超时"),
    INVALID_INTERFACE("000017", "接口尚未实现"),
    MESSAGE_TYPE_ERROR("000018", "消息类型错误"),
    UNAUTHORIZED_ERROR("000019", "无操作权限"),
    LOGIN_SUCCESS("000020", "登录成功"),
    CAPTCHA_ERROR("000021", "验证码错误"),
    SESSION_INVALID("000022", "会话失效,请重新登录!"),
    USERNAME_PASSWORD_ERROR("000023", "用户名密码错误"),
    ACCOUNT_FREEZE_ERROR("000024", "账户冻结"),
    CAPTCHA_EMPTY_ERROR("000025", "验证码不能为空"),
    ACCOUNT_EXIST_ERROR("000026", "用户已存在"),
    ENUM_TYPE_ERROR("000027", "枚举类型错误"),
    HTTP_REQUEST_ERROR("000028", "http请求异常"),
    LOGOUT_SUCCESS("000029", "登出成功"),
    LOGIN_FAIL("000030", "登录失败"),
    REQUEST_LONG("000031", "请求时间失效"),
    REQUEST_REPEAT("000032","请勿重复提交请求"),
    HTTP_REQUEST_METHOD_ERROR("000033", "不支持的http请求方法"),
    UNSUPPORTED_MEDIA_TYPE("000034", "不支持的请求内容格式"),
    NOT_VALID_ID("000035", "无效的ID"),
    GET_LOCAL_IP_ERROR("000036", "获取本地IP错误"),
    NOT_JSON_FORMAT("000037", "不是json格式的数据"),
    UNSUPPORTED_PROTOCAL("000038", "不支持的请求协议"),
    SEND_REQUEST_RESPONSE_FAILURE("000039", "发送请求响应失败，响应码是%s，原因是%s"),
    ;

    public String code;
    public String msg;
    CommonCodeEnum(String code, String msg){
        this.code = code;
        this.msg = msg;
    }

    @Override
    public String getCode() {
        return code;
    }

    @Override
    public String getMsg() {
        return msg;
    }
}
