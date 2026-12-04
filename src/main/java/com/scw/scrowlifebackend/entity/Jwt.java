package com.scw.scrowlifebackend.entity;

import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Encoders;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;

/**
 * JWT 工具类
 * 采用静态工厂模式设计，私有化构造器防止实例化和继承
 */
@Slf4j
public final class Jwt {

    // 生产环境建议从配置文件或环境变量中读取复杂密钥，严禁硬编码弱密码
    private static final String SECRET = Encoders.BASE64.encode(Keys.secretKeyFor(SignatureAlgorithm.HS256).getEncoded());

    // 过期时间：24 小时（单位毫秒）
    public static final long EXPIRE_MILLIS = 1000L * 60 * 60 * 24;

    // 静态字段初始化，无需 init() 方法
    private static final SecretKey KEY =
            Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));

    private void JwtUtil() {
        // 防止实例化
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    /** 生成 token */
    public static String generateToken(String subject, Map<String, Object> claims) {
        long now = System.currentTimeMillis();
        return Jwts.builder()
                .subject(subject) //主题
                .claims(claims) //自定义载荷数据
                .issuedAt(new Date(now)) //签发时间
                .expiration(new Date(now + EXPIRE_MILLIS)) //过期时间
                .signWith(KEY) //签名算法
                .compact(); //生成 token
    }

    /** 校验 token（合法返回 true，过期/篡改/格式错误返回 false） */
    public static boolean validateToken(String token) {
        try {
            parse(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /** 获取 subject */
    public static String getSubject(String token) {
        return parse(token).getSubject();
    }

    /** 获取全部 claims */
    public static Claims getClaims(String token) {
        return parse(token);
    }

    /** 获取单个 claim，例如 getClaim(token, "role", String.class) */
    public static <T> T getClaim(String token, String name, Class<T> type) {
        return parse(token).get(name, type);
    }

    /** 解析并验签，涉及到解析token，如果token错误或已过期则抛出自定义异常 */
    private static Claims parse(String token) {
        try {
        return Jwts.parser()
                .verifyWith(KEY)
                .build()
                .parseSignedClaims(token)
                .getPayload();
        } catch (Exception e) {
            throw new MyException(401, "Token错误或已过期");
        }
    }
}