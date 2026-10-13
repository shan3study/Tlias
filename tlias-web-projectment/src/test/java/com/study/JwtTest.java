package com.study;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.Test;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtTest {

    //创建密钥，32字节，设置为常量
    private static final SecretKey Key = Keys.hmacShaKeyFor("itheima12345678901234567890123456".getBytes());
    /*
    * 生成JWT令牌
    * */
    @Test
    public void setJwt(){
        //自定义信息
        Map<String,Object> claims = new HashMap<>();
        claims.put("name","huangshende");
        claims.put("age","18");


        //1.创建一个JWT对象
        String token = Jwts.builder()  // 入口：开始构建 Token
                .subject("黄神德")//标识Token的属于哪个用户
                .claims(claims)//添加自定义信息
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 5))//设置过期时间,3分钟
                .signWith(Key)//用密钥给token签名
                .compact();//生成JWT令牌字符串 // 出口：生成 Token

        System.out.println(token);
    }

    /*
    * 解析JWT令牌
    * */
    @Test
    public void parseJwt(){
        //动态生成token，避免硬编码token过期
        Map<String,Object> claimsMap = new HashMap<>();
        claimsMap.put("name","黄神德");
        claimsMap.put("age","18");
        String token = Jwts.builder()
                .subject("黄神德")
                .claims(claimsMap)
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 5))
                .signWith(Key)
                .compact();

        Claims claims = Jwts.parser()   // 入口：开始配置解析器
                .verifyWith(Key)//用密钥验证token签名
                .build() // 出口：构建解析器
                .parseSignedClaims(token)//解析 Token
                .getPayload();//获取解析后的 Token，包含自定义信息


        System.out.println(claims);//解析后的 Token，包含自定义信息
        System.out.println(claims.getSubject());//解析后的 Token，标识Token的属于哪个用户
        System.out.println(claims.get("name"));//解析后的 Token，自定义信息的name
        System.out.println(claims.get("age"));//解析后的 Token，自定义信息的age

    }
}