package org.example;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;

import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;


//https://javadoc.io/doc/com.auth0/java-jwt/latest/index.html
public class Main {

    String s = "";

    public static void main(String[] args) {
        var app = new Main();
        app.createToken();
        app.checkToken();
    }


    public void createToken() {
        Calendar instance = Calendar.getInstance();
        instance.add(Calendar.SECOND, 900);

        Map<String, Object> map = new HashMap<>();

        System.out.println(Calendar.getInstance().getTime());
        System.out.println(instance.getTime());

        // 生成令牌
        String token = JWT.create()
                .withHeader(map) // 设置Header 可以不写
                .withClaim("userId", 21) // 设置payload
                .withClaim("username", "张三") // 自定义用户名
                .withExpiresAt(instance.getTime()) // 过期时间
                .sign(Algorithm.HMAC256("!##$d34jd*)#"));// 设置签名

        s = token;
        System.out.println(token);
    }

    public void checkToken() {
        // 创建验证Token的对象
        JWTVerifier jwtVerifier = JWT.require(Algorithm.HMAC256("!##$d34jd*)#")).build();
        DecodedJWT verify = jwtVerifier.verify(s);
        System.out.println("用户Id: " + verify.getClaim("userId").asInt());
        System.out.println("用户名: " + verify.getClaim("username").asString());
    }

}