package com.sponsor;

import com.sponsor.util.EmailUtil;
import com.sponsor.util.OTPGenerator;

public class TestEmail {

    public static void main(String[] args) {

        String otp = OTPGenerator.generateOTP();

        EmailUtil.sendOTP(
                "pavankukkapalli123@gmail.com",
                otp);

        System.out.println("Generated OTP: " + otp);
    }
}