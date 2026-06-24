package com.sponsor;

import com.sponsor.dao.UserDAO;
import com.sponsor.model.User;

public class TestUserDAO {

    public static void main(String[] args) {

        User user = new User(
                "Pavan",
                "pavan123@gmail.com",
                "123456"
        );

        UserDAO userDAO = new UserDAO();

        boolean result = userDAO.registerUser(user);

        if(result) {
            System.out.println("User Registered Successfully");
        } else {
            System.out.println("Registration Failed");
        }
    }
}