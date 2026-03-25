package com.cmt.likesystemproject.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;

public class JwtUtil {

    // 设置jwt令牌密钥
    private static final SecretKey signKey = Keys.secretKeyFor(SignatureAlgorithm.HS256);
    private static Long expiration =  2 * 1000 * 60 * 60L;



    // 获取JWT令牌  这里形参用的Claims类
    public static String getJwt(Map<String,Object> claims){
        String jwts = Jwts.builder()
                .signWith(SignatureAlgorithm.HS256,signKey) //加密方法
                .addClaims(claims)
                .setExpiration(new Date(System.currentTimeMillis() + expiration))  //根据项目设置过期时间 2个小时
                .compact();
        return jwts;
    }

    public static boolean isNeedRenew(Date expiration) {
        long now = System.currentTimeMillis();
        long expireTime = expiration.getTime();
        // 剩余时间 < 20分钟 → 续期
        return expireTime - now < 20 * 60 * 1000;
    }


    // 解析JWT令牌并返回内容
    public static Claims parseJwt(String jwt){
        Claims claims = Jwts.parser()
                .setSigningKey(signKey)
                .parseClaimsJws(jwt)
                .getBody();

        return claims;
    }



}
