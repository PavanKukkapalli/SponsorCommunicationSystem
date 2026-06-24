package com.sponsor;

import com.sponsor.dao.OTPDAO;

public class TestVerifyOTP {

    public static void main(String[] args) {

        OTPDAO otpDAO = new OTPDAO();

        boolean result = otpDAO.verifyOTP(
                "pavan@gmail.com",
                "123456");

        System.out.println(result);
    }
}