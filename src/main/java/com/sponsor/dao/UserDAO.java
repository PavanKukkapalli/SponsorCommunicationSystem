package com.sponsor.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.sponsor.model.User;
import com.sponsor.util.DBConnection;

public class UserDAO {

    public boolean registerUser(User user) {

        boolean status = false;

        try {
            Connection con = DBConnection.getConnection();

            String query =
                "INSERT INTO users(name,email,password) VALUES(?,?,?)";

            PreparedStatement ps =
                con.prepareStatement(query);

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());

            int rows = ps.executeUpdate();

            if(rows > 0) {
                status = true;
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return status;
    }
    public boolean loginUser(String email, String password) {

    boolean status = false;

    try {

        Connection con = DBConnection.getConnection();

        String query =
            "SELECT * FROM users WHERE email=? AND password=?";

        PreparedStatement ps =
            con.prepareStatement(query);

        ps.setString(1, email);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();

        if(rs.next()) {
            status = true;
        }

        rs.close();
        ps.close();
        con.close();

    } catch(Exception e) {
        e.printStackTrace();
    }

    return status;
}
}