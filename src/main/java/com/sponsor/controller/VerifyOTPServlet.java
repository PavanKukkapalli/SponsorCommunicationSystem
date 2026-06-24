package com.sponsor.controller;

import java.io.IOException;

import com.sponsor.dao.OTPDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/verify-otp")
public class VerifyOTPServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String otp = request.getParameter("otp");

        System.out.println("Email = [" + email + "]");
        System.out.println("OTP = [" + otp + "]");

        OTPDAO otpDAO = new OTPDAO();

        boolean result = otpDAO.verifyOTP(email, otp);

        if(result) {
            response.getWriter().write("OTP Verified Successfully");
        } else {
            response.getWriter().write("Invalid OTP");
        }
    }
}