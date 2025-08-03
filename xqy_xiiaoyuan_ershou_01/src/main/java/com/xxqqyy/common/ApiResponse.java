package com.xxqqyy.common;

import lombok.Data;

import java.io.Serializable;

@Data
public class ApiResponse<T> implements Serializable {

    private int code;         // 状态码
    private String msg;       // 响应消息
    private T data;           // 数据体

    private ApiResponse() {}

    private ApiResponse(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    private ApiResponse(int code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    // 成功返回（带数据）
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(ErrorCode.SUCCESS.getCode(), ErrorCode.SUCCESS.getMessage(), data);
    }

    // 成功返回（无数据）
    public static <T> ApiResponse<T> success() {
        return new ApiResponse<>(ErrorCode.SUCCESS.getCode(), ErrorCode.SUCCESS.getMessage(), null);
    }

    // 使用错误码构建失败响应
    public static <T> ApiResponse<T> fail(ErrorCode errorCode) {
        return new ApiResponse<>(errorCode.getCode(), errorCode.getMessage(), null);
    }

    // 自定义消息（错误码 + 消息）
    public static <T> ApiResponse<T> fail(ErrorCode errorCode, String customMessage) {
        return new ApiResponse<>(errorCode.getCode(), customMessage, null);
    }

    // 自定义错误（任意code + msg）
    public static <T> ApiResponse<T> fail(int code, String message) {
        return new ApiResponse<>(code, message, null);
    }

    // 分页返回封装
    public static <T> ApiResponse<PageResponse<T>> page(long total, long pages, long current, long size, java.util.List<T> records) {
        return success(PageResponse.of(total, pages, current, size, records));
    }

    // 链式设置数据（可选）
    public ApiResponse<T> withData(T data) {
        this.setData(data);
        return this;
    }

    public ApiResponse<T> withMsg(String msg) {
        this.setMsg(msg);
        return this;
    }
}
