package com.xxqqyy.utils;

import com.xxqqyy.domain.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtils {

    private final String SECRET = "xqy-super-secret"; // 请改为配置文件读取
    private final long EXPIRATION = 1000 * 60 * 60 * 24; // 1天

    // 生成 token
    public String generateToken(User user) {
        return Jwts.builder()
                .setSubject(user.getUsername())
                .claim("role", user.getRole())
                .claim("id", user.getId())
                .claim("isVerified", user.getIsVerified())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(SignatureAlgorithm.HS512, SECRET)
                .compact();
    }

    // 解析 token
    public Claims getClaims(String token) {
        try {
            return Jwts.parser().setSigningKey(SECRET).parseClaimsJws(token).getBody();
        } catch (JwtException e) {
            throw new RuntimeException("无效的令牌：" + e.getMessage());
        }
    }

    // 判断 token 是否过期
    public boolean isTokenExpired(String token) {
        return getClaims(token).getExpiration().before(new Date());
    }

    // 获取用户名
    public String getUsername(String token) {
        return getClaims(token).getSubject();
    }
}
