package com.sponsor.controller;

import java.io.IOException;

import com.sponsor.dao.UserDAO;
import com.sponsor.util.JWTUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        UserDAO userDAO = new UserDAO();

        boolean result = userDAO.loginUser(email, password);

        if(result) {

    String token = JWTUtil.generateToken(email);

    response.setContentType("application/json");

    response.getWriter().write(
        "{"
        + "\"message\":\"Login Successful\","
        + "\"token\":\"" + token + "\""
        + "}"
    );

} else {

    response.getWriter().write("Invalid Email or Password");

}
    }
}