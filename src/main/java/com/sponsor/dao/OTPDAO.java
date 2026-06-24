package com.sponsor.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.sponsor.model.OTPVerification;
import com.sponsor.util.DBConnection;

public class OTPDAO {

    public boolean saveOTP(OTPVerification otpVerification) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String query =
                "INSERT INTO otp_verification(email, otp) VALUES(?, ?)";

            PreparedStatement ps =
                con.prepareStatement(query);

            ps.setString(1, otpVerification.getEmail());
            ps.setString(2, otpVerification.getOtp());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    public boolean verifyOTP(String email, String otp) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String query =
                "SELECT * FROM otp_verification WHERE email=? AND otp=?";

            PreparedStatement ps =
                con.prepareStatement(query);

            ps.setString(1, email);
            ps.setString(2, otp);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                status = true;
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
}