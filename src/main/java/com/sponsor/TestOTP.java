package com.sponsor;

import com.sponsor.util.OTPGenerator;

public class TestOTP {

    public static void main(String[] args) {

        String otp = OTPGenerator.generateOTP();

        System.out.println("Generated OTP: " + otp);
    }
}