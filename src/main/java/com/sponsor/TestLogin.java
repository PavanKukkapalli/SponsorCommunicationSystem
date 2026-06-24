package com.sponsor;

import com.sponsor.dao.UserDAO;

public class TestLogin {

    public static void main(String[] args) {

        UserDAO userDAO = new UserDAO();

        boolean result =
            userDAO.loginUser(
                "pavan@gmail.com",
                "123456"
            );

        if(result) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Invalid Email or Password");
        }
    }
}