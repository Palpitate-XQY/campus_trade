package com.xxqqyy.common;

public enum ErrorCode {

    SUCCESS(200, "成功"),
    BAD_REQUEST(400, "请求参数错误"),
    UNAUTHORIZED(401, "未认证"),
    FORBIDDEN(403, "无权限访问"),
    NOT_FOUND(404, "资源未找到"),
    METHOD_NOT_ALLOWED(405, "请求方法不支持"),
    CONFLICT(409, "资源冲突"),
    INTERNAL_SERVER_ERROR(500, "服务器内部错误"),
    DATABASE_ERROR(600, "数据库操作异常"),
    FILE_UPLOAD_ERROR(601, "文件上传失败"),
    VALIDATION_ERROR(602, "参数校验失败"),
    AUTH_FAILED(603, "认证失败"),
    RATE_LIMIT(604, "请求过于频繁，请稍后重试"),
    // 自定义业务错误码
    PRODUCT_NOT_FOUND(1001, "商品不存在"),
    USER_NOT_FOUND(1002, "用户不存在"),
    OPERATION_FAILED(1003, "操作失败"),
    DUPLICATE_ENTRY(1004, "重复数据"),
    EMAILEXIST(1005, "邮箱已存在"),
    USERNAMEEXIST(1006, "用户名已存在"),
    NO_AUTH(1007,"未登录"),
    INVALID_CODE(1008, "验证码错误或已过期"),
    PARAMS_ERROR(1009, "审核状态不能为空"),
    PRODUCT_UNAVAILABLE(1010, "商品不可用"),
    PARAM_ERROR(1011, "参数错误"),
    FILE_NAME_ERROR(1012, "文件名错误");

    private final int code;
    private final String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() { return code; }
    public String getMessage() { return message; }
}
