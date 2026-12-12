package com.example;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String user = request.getParameter("username");
        String pass = request.getParameter("password");

        // Simple hardcoded auth - replace with DB/LDAP/etc. later
        // Login: admin / 12345 (set the SHOESTORE_PASSWORD environment variable to use a different password)
        String expected = System.getenv("SHOESTORE_PASSWORD");
        if (expected == null || expected.isBlank()) {
            expected = "12345";
        }
        if ("admin".equals(user) && expected.equals(pass)) {
            HttpSession session = request.getSession();
            request.changeSessionId();
            session.setAttribute("user", user);
            response.sendRedirect(request.getContextPath() + "/admin");
        } else {
            response.sendRedirect(request.getContextPath() + "/login.jsp?error=1");
        }
    }
}
