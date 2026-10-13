package com.study.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;

public class JwtUtils {

    public static final SecretKey key = Keys.hmacShaKeyFor("shuaqishuaqishuaqishuaqishuaqiqi".getBytes());//32字节，设置为常量
    public static final Date latetime = new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 2);//2小时有效时间

    /*
    * 生成JWT令牌
    * */
    public static String setJwt(HashMap<String,Object> claims){
        //1.创建一个JWT对象
        return Jwts.builder()  // 入口：开始构建 Token
                .claims(claims)//添加自定义信息
                .expiration(latetime)//设置过期时间,2小时
                .signWith(key)//用密钥给token签名
                .compact();//生成JWT令牌字符串 // 出口：生成 Token
    }

    /*
    * 解析JWT令牌
    * */
    public static Claims parseJwt(String token){
        return Jwts.parser()   // 入口：开始配置解析器
                .verifyWith(key)//用密钥验证token签名
                .build() // 出口：构建解析器
                .parseSignedClaims(token)//解析 Token
                .getPayload();//获取解析后的 Token，包含自定义信息

    }
}