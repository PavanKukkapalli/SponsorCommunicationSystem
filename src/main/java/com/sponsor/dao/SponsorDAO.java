package com.sponsor.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.sponsor.model.Sponsor;
import com.sponsor.util.DBConnection;

public class SponsorDAO {

    public boolean addSponsor(Sponsor sponsor) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String query =
                "INSERT INTO sponsors(company_name, contact_person, email, phone, industry, sponsorship_type, amount, status) VALUES(?,?,?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, sponsor.getCompanyName());
            ps.setString(2, sponsor.getContactPerson());
            ps.setString(3, sponsor.getEmail());
            ps.setString(4, sponsor.getPhone());
            ps.setString(5, sponsor.getIndustry());
            ps.setString(6, sponsor.getSponsorshipType());
            ps.setDouble(7, sponsor.getAmount());
            ps.setString(8, sponsor.getStatus());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
}