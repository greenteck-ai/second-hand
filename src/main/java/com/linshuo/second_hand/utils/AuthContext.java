package com.linshuo.second_hand.utils;

import com.linshuo.second_hand.entity.enums.RoleEnum;
import com.linshuo.second_hand.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * 认证上下文工具类
 * 提供统一的权限认证方法
 */
public class AuthContext {

    /**
     * 获取当前用户ID
     */
    public static Long getCurrentUserId(HttpServletRequest request) {
        return (Long) request.getAttribute("userId");
    }

    /**
     * 获取当前用户名
     */
    public static String getCurrentUsername(HttpServletRequest request) {
        return (String) request.getAttribute("username");
    }

    /**
     * 获取当前用户角色
     */
    public static RoleEnum getCurrentUserRole(HttpServletRequest request) {
        return (RoleEnum) request.getAttribute("role");
    }

    /**
     * 检查用户是否已认证
     */
    public static boolean isAuthenticated(HttpServletRequest request) {
        return request.getAttribute("userId") != null;
    }

    /**
     * 获取当前用户权限列表
     */
    @SuppressWarnings("unchecked")
    public static List<String> getCurrentUserPermissions(HttpServletRequest request) {
        return (List<String>) request.getAttribute("permissions");
    }

    /**
     * 检查当前用户是否有指定权限
     */
    public static boolean hasPermission(HttpServletRequest request, String permissionCode) {
        List<String> permissions = getCurrentUserPermissions(request);
        return permissions != null && permissions.contains(permissionCode);
    }

    /**
     * 检查当前用户是否有任意一个权限
     */
    public static boolean hasAnyPermission(HttpServletRequest request, String... permissionCodes) {
        List<String> permissions = getCurrentUserPermissions(request);
        if (permissions == null) return false;

        for (String permissionCode : permissionCodes) {
            if (permissions.contains(permissionCode)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 检查当前用户是否有所有权限
     */
    public static boolean hasAllPermissions(HttpServletRequest request, String... permissionCodes) {
        List<String> permissions = getCurrentUserPermissions(request);
        if (permissions == null) return false;

        for (String permissionCode : permissionCodes) {
            if (!permissions.contains(permissionCode)) {
                return false;
            }
        }
        return true;
    }

    /**
     * 获取当前用户完整信息
     */
    public static User getCurrentUser(HttpServletRequest request) {
        if (!isAuthenticated(request)) {
            return null;
        }
        User user = new User();
        user.setId(getCurrentUserId(request));
        user.setUserName(getCurrentUsername(request));
        user.setRole(getCurrentUserRole(request));
        return user;
    }

    /**
     * 检查当前用户是否是管理员
     */
    public static boolean isAdmin(HttpServletRequest request) {
        RoleEnum role = getCurrentUserRole(request);
        return role != null && role == RoleEnum.ADMIN;
    }

    /**
     * 检查当前用户是否是普通用户
     */
    public static boolean isUser(HttpServletRequest request) {
        RoleEnum role = getCurrentUserRole(request);
        return role != null && role == RoleEnum.USER;
    }
}