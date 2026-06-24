package com.sponsor.model;

public class OTPVerification {

    private int id;
    private String email;
    private String otp;

    public OTPVerification() {
    }

    public OTPVerification(String email, String otp) {
        this.email = email;
        this.otp = otp;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }
}