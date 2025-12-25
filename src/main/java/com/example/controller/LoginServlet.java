package com.example.controller;

import com.example.service.AuthService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

///login/id


@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private AuthService authService;

    // Called once when servlet is created
    @Override
    public void init() {
        authService = new AuthService();
    }
//socket > connector
    // Handles POST request
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, java.io.IOException {

        // Read request parameters
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // Business logic

        boolean isValid = authService.authenticate(username, password);

        if (isValid) {
            // Create session and store user
            HttpSession session = request.getSession();
            session.setAttribute("user", username);

            // Redirect to dashboard
            response.sendRedirect("dashboard.jsp");
        } else {
            // Forward back with error message
            request.setAttribute("error", "Invalid username or password");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}

