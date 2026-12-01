package com.bookstore;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (username != null && !username.trim().isEmpty()
                && password != null && !password.trim().isEmpty()) {

            HttpSession session = request.getSession();
            session.setAttribute("username", username);
            response.sendRedirect("catalog");
        } else {
            response.sendRedirect("login.html?error=1");
        }
    }
}