package com.sponsor;

import com.sponsor.dao.OTPDAO;
import com.sponsor.model.OTPVerification;

public class TestOTPDAO {

    public static void main(String[] args) {

        OTPVerification otp =
                new OTPVerification(
                        "pavan@gmail.com",
                        "123456");

        OTPDAO otpDAO = new OTPDAO();

        boolean result = otpDAO.saveOTP(otp);

        if(result) {
            System.out.println("OTP Saved Successfully");
        } else {
            System.out.println("OTP Save Failed");
        }
    }
}