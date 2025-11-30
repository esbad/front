package com.zafu.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.Map;

/**
 * JWT 工具类
 * 使用 @Component 标记为 Spring 组件，以便读取 application.yml 中的配置
 */
@Component
public class JwtUtils {

    // 从配置文件中读取 jwt.secret
    @Value("${jwt.secret}")
    private String secret;

    // 从配置文件中读取 jwt.expiration
    @Value("${jwt.expiration}")
    private long expiration;

    /**
     * 生成 Token
     * @param claims 载荷数据 (如 userId, username)
     * @return 加密后的 Token 字符串
     */
    public String generateToken(Map<String, Object> claims) {
        return Jwts.builder()
                .setClaims(claims)
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(SignatureAlgorithm.HS256, secret)
                .compact();
    }

    /**
     * 解析 Token 获取 Claims
     * @param token 前端传来的 Token 字符串
     * @return Claims 对象，如果解析失败返回 null
     */
    public Claims getClaimsByToken(String token) {
        try {
            return Jwts.parser()
                    .setSigningKey(secret)
                    .parseClaimsJws(token)
                    .getBody();
        } catch (Exception e) {
            // 解析失败（可能是 Token 过期、被篡改或格式错误）
            return null;
        }
    }
}