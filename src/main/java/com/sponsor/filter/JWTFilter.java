package com.sponsor.filter;

import java.io.IOException;

import com.sponsor.util.JWTUtil;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebFilter("/dashboard")
public class JWTFilter implements Filter {

    @Override
public void doFilter(ServletRequest request,
                     ServletResponse response,
                     FilterChain chain)
        throws IOException, ServletException {
            System.out.println("JWT Filter Executed");

    HttpServletRequest req = (HttpServletRequest) request;
    HttpServletResponse res = (HttpServletResponse) response;

    String authHeader = req.getHeader("Authorization");
    System.out.println("Authorization Header: " + authHeader);

    if (authHeader != null && authHeader.startsWith("Bearer ")) {

        String token = authHeader.substring(7);
        System.out.println("Extracted Token: " + token);

        if (JWTUtil.validateToken(token)) {

            chain.doFilter(request, response);
            return;
        }
    }

    res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
    res.getWriter().write("Invalid or Missing JWT Token");
}
}