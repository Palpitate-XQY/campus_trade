package com.xxqqyy.utils;

import com.xxqqyy.domain.entity.LoginUser;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public class SecurityUtils {

    /**
     * 获取当前登录用户信息（从上下文中）
     */
    public static LoginUser getLoginUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) {
            throw new RuntimeException("用户未登录");
        }
        Object principal = authentication.getPrincipal();
        if (principal instanceof LoginUser) {
            return (LoginUser) principal;
        } else {
            throw new RuntimeException("用户身份信息异常");
        }
    }

    /**
     * 获取当前登录用户 ID
     */
    public static Long getUserId() {
        return getLoginUser().getUser().getId();
    }

    /**
     * 获取当前登录用户名
     */
    public static String getUsername() {
        return getLoginUser().getUser().getUsername();
    }

    /**
     * 判断是否是管理员用户
     */
    public static boolean isAdmin() {
        String role = getLoginUser().getUser().getRole();
        return "admin".equalsIgnoreCase(role);
    }
}
