package com.linshuo.second_hand.interceptor;

import com.linshuo.second_hand.entity.enums.RoleEnum;
import com.linshuo.second_hand.utils.JWTUtils;
import io.jsonwebtoken.Claims;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;

/**
 * JWT 认证拦截器
 * 用于验证用户身份和提取用户信息
 */
@Component
public class JwtAuthenticationInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 1. 获取请求头中的 Authorization 字段
        String authHeader = request.getHeader("Authorization");

        // 2. 检查 Authorization 头是否存在且格式正确
        if (!StringUtils.hasText(authHeader) || !authHeader.startsWith("Bearer ")) {
            // 如果没有有效的认证头，返回 401 未授权
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write("{\"code\":\"401\",\"msg\":\"未提供有效的认证信息\"}");
            return false;
        }

        // 3. 提取 JWT Token（去掉 "Bearer " 前缀）
        String token = authHeader.substring(7);

        try {
            // 4. 验证并解析 JWT Token（parseToken内部会验证）
            JWTUtils.parseToken(token);

            // 5. 检查 Token 是否过期
            if (JWTUtils.isTokenExpired(token)) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.setContentType("application/json;charset=UTF-8");
                response.getWriter().write("{\"code\":\"401\",\"msg\":\"Token已过期，请重新登录\"}");
                return false;
            }

            // 6. 从 Token 中提取用户信息并设置到请求属性中
            Long userId = JWTUtils.getUserIdFromToken(token);
            String username = JWTUtils.getUsernameFromToken(token);

            // 设置用户基础信息
            request.setAttribute("userId", userId);
            request.setAttribute("username", username);

            // 设置用户角色（从Token中获取，如果没有则默认为USER）
            RoleEnum role = getRoleFromToken(token);
            request.setAttribute("role", role);

            // 设置用户权限列表（根据角色获取）
            List<String> permissions = getPermissionsFromRole(role);
            request.setAttribute("permissions", permissions);

            // 7. 认证通过，继续执行后续的请求处理
            return true;

        } catch (Exception e) {
            // 8. Token 验证失败（格式错误、签名错误等）
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write("{\"code\":\"401\",\"msg\":\"Token验证失败，请重新登录\"}");
            return false;
        }
    }

    /**
     * 从Token中获取用户角色
     * @param token JWT Token
     * @return 用户角色，默认为USER
     */
    private RoleEnum getRoleFromToken(String token) {
        try {
            Claims claims = JWTUtils.parseToken(token);
            String roleStr = claims.get("role", String.class);
            if (roleStr != null) {
                return RoleEnum.valueOf(roleStr);
            }
        } catch (Exception e) {
            // 如果Token中没有角色信息或解析失败，返回默认角色
        }
        return RoleEnum.USER;
    }

    /**
     * 根据角色获取权限列表
     * @param role 用户角色
     * @return 权限列表
     */
    private List<String> getPermissionsFromRole(RoleEnum role) {
        List<String> permissions = new ArrayList<>();
        
        if (role == null) {
            role = RoleEnum.USER;
        }
        
        switch (role) {
            case ADMIN:
                // 管理员拥有所有权限
                permissions.add("product:create");
                permissions.add("product:update");
                permissions.add("product:delete");
                permissions.add("product:view");
                permissions.add("carpool:create");
                permissions.add("carpool:update");
                permissions.add("carpool:delete");
                permissions.add("carpool:view");
                permissions.add("user:manage");
                permissions.add("comment:manage");
                break;
            case USER:
                // 普通用户权限
                permissions.add("product:create");
                permissions.add("product:update");
                permissions.add("product:view");
                permissions.add("carpool:create");
                permissions.add("carpool:update");
                permissions.add("carpool:view");
                permissions.add("comment:create");
                permissions.add("comment:view");
                break;
            default:
                // 默认只有查看权限
                permissions.add("product:view");
                permissions.add("carpool:view");
                permissions.add("comment:view");
                break;
        }
        
        return permissions;
    }
}
