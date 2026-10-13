package com.study;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.Test;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class ExerciseJwtTest {
    private static final SecretKey key = Keys.hmacShaKeyFor("12345678901234567890123456789012".getBytes());//32字节，设置为常量

    @Test
    public void testJwt(){
        //自定义信息
        Map<String,Object> claims = new HashMap<>();
        claims.put("id",1);
        claims.put("name","姓名");

        //设置jwt令牌
        String token = Jwts.builder()
                .subject("用户名")
                .claims(claims)
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 5))//设置过期时间,3分钟
                .signWith(key)
                .compact();//生成JWT令牌字符串 // 出口：生成 Token

        System.out.println(token);

        //解析jwt令牌
        Claims claim = Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();

        System.out.println(claim);

    }
}
