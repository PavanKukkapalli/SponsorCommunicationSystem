package com.sponsor;

import com.sponsor.util.JWTUtil;

public class TestJWT {

    public static void main(String[] args) {

        String token = JWTUtil.generateToken("pavan@gmail.com");

        System.out.println("JWT Token:");
        System.out.println(token);
    }
}