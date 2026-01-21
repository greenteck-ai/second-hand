package com.linshuo.second_hand.utils;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.SecretKey;

/**
 * JWT工具类，用于生成和验证JWT Token
 */
public class JWTUtils {

    // 签名密钥，实际项目中应从配置文件中读取
    private static final String SECRET = "your-256-bit-secret-your-256-bit-secret";
    // Token有效期(毫秒)，默认2小时
    private static final long EXPIRATION = 7200000;

    /**
     * 生成JWT Token
     * @param username 用户名
     * @param userId 用户ID
     * @return 生成的Token
     */
    public static String generateToken(String username, Long userId) {
        return generateToken(username, userId, null);
    }

    /**
     * 生成JWT Token（包含角色信息）
     * @param username 用户名
     * @param userId 用户ID
     * @param role 用户角色
     * @return 生成的Token
     */
    public static String generateToken(String username, Long userId, String role) {
        // 生成安全密钥
        SecretKey key = Keys.hmacShaKeyFor(SECRET.getBytes());

        // 设置Token过期时间
        Date expireDate = new Date(System.currentTimeMillis() + EXPIRATION);

        // 添加JWT的私有声明
        Map<String, Object> claims = new HashMap<>();
        claims.put("username", username);
        claims.put("userId", userId);
        if (role != null) {
            claims.put("role", role);
        }

        // 生成Token
        return Jwts.builder()
                .setClaims(claims) // 私有声明
                .setIssuedAt(new Date()) // 签发时间
                .setExpiration(expireDate) // 过期时间
                .signWith(key) // 签名算法和密钥
                .compact();
    }

    /**
     * 验证并解析JWT Token
     * @param token 要验证的Token
     * @return Claims对象，包含解析出的数据
     * @throws ExpiredJwtException Token过期异常
     * @throws UnsupportedJwtException Token格式错误异常
     * @throws MalformedJwtException Token构造错误异常
     * @throws SignatureException 签名验证失败异常
     * @throws IllegalArgumentException 非法参数异常
     */
    public static Claims parseToken(String token) throws ExpiredJwtException, UnsupportedJwtException,
            MalformedJwtException, SignatureException, IllegalArgumentException {
        SecretKey key = Keys.hmacShaKeyFor(SECRET.getBytes());
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    /**
     * 检查Token是否过期
     * @param token 要检查的Token
     * @return 是否过期
     */
    public static boolean isTokenExpired(String token) {
        try {
            Claims claims = parseToken(token);
            Date expiration = claims.getExpiration();
            return expiration.before(new Date());
        } catch (Exception e) {
            return true;
        }
    }

    /**
     * 从Token中获取用户名
     * @param token Token
     * @return 用户名
     */
    public static String getUsernameFromToken(String token) {
        Claims claims = parseToken(token);
        return claims.get("username", String.class);
    }

    /**
     * 从Token中获取用户ID
     * @param token Token
     * @return 用户ID
     */
    public static Long getUserIdFromToken(String token) {
        Claims claims = parseToken(token);
        return claims.get("userId", Long.class);
    }

    /**
     * 从Token中获取用户角色
     * @param token Token
     * @return 用户角色
     */
    public static String getRoleFromToken(String token) {
        Claims claims = parseToken(token);
        return claims.get("role", String.class);
    }
}
