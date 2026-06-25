package com.sponsor;

import com.sponsor.dao.SponsorDAO;
import com.sponsor.model.Sponsor;

public class TestSponsorDAO {

    public static void main(String[] args) {

        Sponsor sponsor = new Sponsor(
                "Google",
                "John Smith",
                "john@google.com",
                "9876543210",
                "Technology",
                "Gold",
                50000.00,
                "Pending"
        );

        SponsorDAO sponsorDAO = new SponsorDAO();

        boolean result = sponsorDAO.addSponsor(sponsor);

        if (result) {
            System.out.println("Sponsor Added Successfully");
        } else {
            System.out.println("Sponsor Add Failed");
        }
    }
}