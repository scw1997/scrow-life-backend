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
    private static final String SECRET_KEY = Encoders.BASE64.encode(Keys.secretKeyFor(SignatureAlgorithm.HS256).getEncoded());

    // 默认过期时间：30分钟（毫秒）
    public static final long EXPIRATION_MS = 30 * 60 * 1000L;

    /**
     * 私有化构造器，防止外部实例化和子类继承
     */
    private Jwt() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    /**
     * 获取签名密钥对象
     * 使用 HS256 算法时，密钥长度必须 >= 256位 (32字节)，否则会抛出 WeakKeyException
     */
    private static SecretKey getSignKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));
    }
    private static boolean isStandardClaim(String key) {
        return "sub".equals(key) || "iat".equals(key) || "exp".equals(key)
                || "jti".equals(key) || "iss".equals(key) || "nbf".equals(key);
    }

    /**
     * 生成 JWT Token
     * @param subject 主题（通常是用户ID或用户名）
     * @param claims 自定义载荷数据（如角色、权限等）
     * @return JWT 字符串
     */
    public static String generateToken(String subject, Map<String, Object> claims) {
        Date now = new Date();
        Date expireDate = new Date(now.getTime() + EXPIRATION_MS);

        JwtBuilder builder = Jwts.builder()
                .setSubject(subject)                    // 设置主题
                .setIssuedAt(now)                       // 签发时间
                .setExpiration(expireDate)              // 过期时间
                .setId(java.util.UUID.randomUUID().toString()) // 唯一标识(JTI)，防重放攻击
                .signWith(getSignKey(), SignatureAlgorithm.HS256); // HS256 算法签名

        // 合并自定义声明（claims字段越多，Token越长）
        if (claims != null && !claims.isEmpty()) {
                builder.setClaims(claims);

        }

        return builder.compact(); // 触发编码与签名，输出最终Token字符串
    }

    public static Claims parseToken(String token) {
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(getSignKey()) // 必须使用相同的密钥进行验签
                    .build()
                    .parseClaimsJws(token)       // 解析并验证签名和有效期
                    .getBody();                  // 获取 Payload
        } catch (ExpiredJwtException e) {
            //token过期
            throw new RuntimeException("JWT Token 已过期", e);
        } catch (SignatureException | MalformedJwtException e) {
            //token无效
            throw new RuntimeException("无效的 JWT Token", e);
        }
    }

    public static boolean validateToken(String token) {
        try {
            parseToken(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    //获取主题（通常是用户ID或用户名）
    public static String getSubjectFromToken(String token) {
        return parseToken(token).getSubject();
    }


    /** 获取 claims 中的字段值（token 重载：内部会解析） */
    public static Object getClaimFromToken(String token, String key) {
        return parseToken(token).get(key);
    }
}