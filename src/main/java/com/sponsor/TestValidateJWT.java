package com.sponsor;

import com.sponsor.util.JWTUtil;

public class TestValidateJWT {

    public static void main(String[] args) {

        String token = JWTUtil.generateToken("pavan@gmail.com");

        System.out.println("Generated Token:");
        System.out.println(token);

        boolean valid = JWTUtil.validateToken(token);
        System.out.println("Token Valid: " + valid);

        String email = JWTUtil.extractEmail(token);
        System.out.println("Email: " + email);
    }
}