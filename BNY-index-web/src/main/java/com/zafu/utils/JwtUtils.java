package com.zafu.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;

/**
 * JWT 工具类 (适配 JJWT 0.12.x + Spring Boot 3)
 */
@Component
public class JwtUtils {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private long expiration;

    /**
     * 生成加密 Key
     * 新版 JJWT 强制要求使用 SecretKey 对象，而不是直接传字符串
     */
    private SecretKey getSignInKey() {
        // ⚠️ 注意：你的配置文件里的 secret 字符串长度必须大于 32 个字符！
        // 否则这里会报错 "Key length must be at least 256 bits"
        byte[] keyBytes = secret.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    /**
     * 生成 Token
     */
    public String generateToken(Map<String, Object> claims) {
        return Jwts.builder()
                .claims(claims) // 设置载荷
                .issuedAt(new Date(System.currentTimeMillis())) // 签发时间
                .expiration(new Date(System.currentTimeMillis() + expiration)) // 过期时间
                .signWith(getSignInKey(), Jwts.SIG.HS256) // 签名：使用 Key 对象
                .compact();
    }

    /**
     * 解析 Token 获取 Claims
     */
    public Claims getClaimsByToken(String token) {
        try {
            return Jwts.parser()
                    .verifyWith(getSignInKey()) // 设置签名密钥
                    .build()
                    .parseSignedClaims(token) // 解析
                    .getPayload(); // 获取载荷 (旧版本叫 getBody)
        } catch (Exception e) {
            // 解析失败（过期、篡改、格式错误等）
            e.printStackTrace(); // 建议开发时打印错误日志
            return null;
        }
    }
}