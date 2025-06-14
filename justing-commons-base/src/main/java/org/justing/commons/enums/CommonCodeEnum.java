package org.justing.commons.enums;

import org.justing.commons.exception.CodeEnum;

/**
 * WARN:如果正式项目中要用，则要扩展CodeEnum
 * <p>
 * 通用的错误信息enum，以00开头，扩展的enum则以其他数字开头
 *
 * @author liuzhangsheng
 * @create 2019/4/1
 */
public enum CommonCodeEnum implements CodeEnum {
    SUCCESS("000000", "成功"),
    SYSTEM_ERROR("000001", "操作失败"),
    SERVER_ERROR("000002", "服务器错误，请稍后再试！"),
    SESSION_INVALID("000003", "会话失效,请重新登录!"),
    NEVER_HAPPEN("000004", "不会触及的异常，只用在代码中做辅助"),
    UNKNOWN_RESULT("000100", "操作结果未知"),
    OTHER_ERROR("000102", "其它错误"),
    BIZ_ERROR("000103", "业务错误"),
    BIZ_WARN("000104", "业务警告"),
    ENUM_TYPE_ERROR("000105", "枚举类型错误"),
    NOT_VALID_ID("000106", "无效的ID"),
    GET_LOCAL_IP_ERROR("000107", "获取本地IP错误"),
    INVALID_URL("000108", "无效的url"),

    //-------签名相关-----
    SIGN_ERROR("000200", "签名错误"),
    CAN_NOT_SIGN_ERROR("000201", "因未知原因导致签名失败"),
    TOKEN_ERROR("000202", "token错误"),
    TOKEN_OVER_LIMIT("000203", "token调用次数超限"),
    INIT_MD5_ERROR("000204", "md5初始化失败"),

    //-------参数相关-----
    PARAM_ERROR("000300", "参数错误"),
    PARAM_MISSING("000301", "参数缺少"),
    DATA_STATUS_ERROR("000302", "数据状态错误"),
    FIELD_CAN_NOT_EMPTY("000303", "字段名%s不能为空"),
    MIN_MAX_CUSTOM_ANNOTATION_ERROR("000304", "MinMaxCustom注解只支持short，int，long，float，double，BigInteger，BigDecimal"),
    FIELD_VALUE_RANGE_ERROR("000305", "字段名%s大小范围为%d-%d"),
    FIELD_VALUE_MISMATCH_RULE("000306", "字段名%s不符合规则"),
    FAILURE_GET_FILED_VALUE("000307", "获取字段值失败，字段名为%s"),
    FAILURE_PARSE_GET_METHOD("000308", "没有获取到get方法，字段名为%s"),
    PARAM_ERROR_WITH_ARGS("000309", "参数错误：%s"),

    //-------接口相关-----
    INTERFACE_INVOKE_OVER_LIMIT("000400", "接口调用次数超限"),
    INTERFACE_OVERTIME("000401", "请求接口时间超时"),
    INVALID_INTERFACE("000402", "接口尚未实现"),
    MESSAGE_TYPE_ERROR("000403", "消息类型错误"),
    UNAUTHORIZED_ERROR("000404", "无操作权限"),
    REQUEST_TOO_LONG("000405", "请求时间失效"),
    REQUEST_REPEATED("000406", "请勿重复提交请求"),
    ERROR_RETURN_TYPE("000407", "错误的接口实现：返回类型错误"),

    //-------登录、账户、权限相关-----
    LOGIN_SUCCESS("000500", "登录成功"),
    CAPTCHA_ERROR("000501", "验证码错误"),
    USERNAME_PASSWORD_ERROR("000502", "用户名密码错误"),
    ACCOUNT_FREEZE_ERROR("000503", "账户冻结"),
    CAPTCHA_EMPTY_ERROR("000504", "验证码不能为空"),
    ACCOUNT_EXIST_ERROR("000505", "账户已存在"),
    LOGOUT_SUCCESS("000506", "登出成功"),
    LOGIN_FAIL("000507", "登录失败"),
    EXCESSIVE_ATTEMPTS("000508", "登录尝试次数过多"),
    ACCOUNT_NOT_EXIST_ERROR("000509", "账户不存在"),
    PASSWORD_AND_CONFIRM_PASSWORD_NOT_EQUAL("000510", "密码与确认密码不一致"),
    CAPTCHA_REQUEST_TOO_FAST("000511", "验证码请求的太快了，请稍候"),

    //-------http相关-----
    HTTP_REQUEST_ERROR("000600", "http请求异常"),
    HTTP_REQUEST_METHOD_ERROR("000601", "不支持的http请求方法"),
    UNSUPPORTED_MEDIA_TYPE("000602", "不支持的请求内容格式"),
    NOT_JSON_FORMAT("000603", "不是json格式的数据"),
    UNSUPPORTED_PROTOCOL("000604", "不支持的请求协议"),
    SEND_REQUEST_RESPONSE_FAILURE("000605", "发送请求响应失败，响应码是%s，原因是%s"),

    //-------文件上传相关-----
    FILE_NOT_EXISTS("000700", "文件不存在"),
    UPLOAD_FILE_IS_EMPTY("000701", "上传文件为空"),
    DOWNLOAD_FILE_FAILURE("000702", "下载文件失败"),
    GET_FILE_SUFFIX_FAILURE("000703", "获取文件后缀失败"),
    UPLOAD_FILE_SIZE_EXCEEDED("000704", "文件大小超出限制"),
    ERROR_GET_UPLOAD_FILE_STREAM("000705", "获取上传文件流时出现异常"),
    SUPPORT_IMAGE_TYPE_ERROR("000706", "不支持的图片类型"),
    UPLOAD_FILE_ERROR_GET_URL("000707", "文件上传后获取链接失败"),

    //-------json相关-----
    OBJECT_TO_JSON_ERROR("000800", "对象转json错误"),
    OBJECT_TO_JSON_BYTES_ERROR("000800", "对象转json bytes错误"),
    JSON_BYTES_TO_OBJECT_ERROR("000801", "json bytes转对象错误"),
    JSON_TO_OBJECT_ERROR("000802", "json转对象错误"),
    JSON_TO_LIST_ERROR("000803", "json转List错误"),
    JSON_TO_MAP_ERROR("000804", "json转Map错误"),
    JSON_TO_JSON_NODE_ERROR("000805", "json转JsonNode错误"),
    JSON_NODE_TO_OBJECT_ERROR("000806", "jsonNode转对象错误"),
    JSON_TO_ARRAY_ERROR("000807", "json转Array错误"),
    JSON_INPUT_STREAM_TO_OBJECT_ERROR("000808", "json字节流转对象错误"),
    OBJECT_TO_JSON_OUTPUT_STREAM_ERROR("000809", "对象转json字节流错误"),

    //-------身份证相关---------
    INVALID_ID_CARD_15("000900", "无效的15位身份证号：%s"),
    ;

    public String code;
    public String msg;

    CommonCodeEnum(String code, String msg) {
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
