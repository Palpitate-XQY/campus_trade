package com.xxqqyy.config.handler;

import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.common.ErrorCode;
import com.xxqqyy.exception.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.validation.ConstraintViolationException;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 处理自定义业务异常
     */
    @ExceptionHandler(BusinessException.class)
    public ApiResponse<?> handleBusinessException(BusinessException ex) {
        log.warn("业务异常: {}", ex.getMessage());
        return ApiResponse.fail(ex.getCode(), ex.getMessage());
    }

    /**
     * 参数校验失败（实体类）
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ApiResponse<?> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        String message = ex.getBindingResult().getFieldError().getDefaultMessage();
        return ApiResponse.fail(ErrorCode.VALIDATION_ERROR.getCode(), message);
    }

    /**
     * 参数校验失败（如 @RequestParam）
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public ApiResponse<?> handleConstraintViolationException(ConstraintViolationException ex) {
        return ApiResponse.fail(ErrorCode.VALIDATION_ERROR.getCode(), ex.getMessage());
    }

    /**
     * 用户认证失败（用户名或密码错误等）
     */
    @ExceptionHandler(BadCredentialsException.class)
    public ApiResponse<?> handleBadCredentialsException(BadCredentialsException ex) {
        return ApiResponse.fail(ErrorCode.AUTH_FAILED.getCode(), "用户名或密码错误");
    }

    /**
     * 用户未登录或 token 无效
     */
    @ExceptionHandler(AuthenticationException.class)
    public ApiResponse<?> handleAuthenticationException(AuthenticationException ex) {
        return ApiResponse.fail(ErrorCode.UNAUTHORIZED.getCode(), "未登录或登录状态过期");
    }

    /**
     * 权限不足
     */
    @ExceptionHandler(AccessDeniedException.class)
    public ApiResponse<?> handleAccessDeniedException(AccessDeniedException ex) {
        return ApiResponse.fail(ErrorCode.FORBIDDEN.getCode(), "无访问权限");
    }

    /**
     * 其他异常
     */
    @ExceptionHandler(Exception.class)
    public ApiResponse<?> handleException(Exception ex) {
        log.error("系统异常:", ex);
        return ApiResponse.fail(ErrorCode.INTERNAL_SERVER_ERROR.getCode(), "系统错误，请联系管理员");
    }
}
