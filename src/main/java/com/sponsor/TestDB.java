package com.sponsor;

import java.sql.Connection;

import com.sponsor.util.DBConnection;

public class TestDB {

    public static void main(String[] args) {

        Connection con = DBConnection.getConnection();

        if(con != null) {
            System.out.println("Database Connected Successfully");
        } else {
            System.out.println("Connection Failed");
        }
    }
}