package com.example;

import entity.Cart;
import entity.CartSummary;
import entity.Order;
import entity.ProductsDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/** Checkout: GET shows the shipping form, POST places the order and shows the confirmation. No payment is taken. */
@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {
    private final ProductsDAO dao = new ProductsDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        CartSummary summary = CartSummary.of(CartServlet.cart(req, false), dao);
        if (summary.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/cart");
            return;
        }
        req.setAttribute("summary", summary);
        req.getRequestDispatcher("/checkout.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Cart cart = CartServlet.cart(req, false);
        CartSummary summary = CartSummary.of(cart, dao);
        if (cart == null || summary.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/cart");
            return;
        }
        String name = Params.text(req, "name");
        String email = Params.text(req, "email");
        String address = Params.text(req, "address");

        List<String> errors = new ArrayList<>();
        if (name.isEmpty() || name.length() > 80) {
            errors.add("Please enter your name (up to 80 characters).");
        }
        if (email.length() > 120 || !email.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
            errors.add("Please enter a valid email address.");
        }
        if (address.length() < 5 || address.length() > 300) {
            errors.add("Please enter a shipping address (5 to 300 characters).");
        }
        if (!errors.isEmpty()) {
            req.setAttribute("errors", errors);
            req.setAttribute("summary", summary);
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            req.getRequestDispatcher("/checkout.jsp").forward(req, resp);
            return;
        }
        req.getSession().setAttribute("lastOrder", new Order(name, email, address, summary));
        cart.clear();
        resp.sendRedirect(req.getContextPath() + "/order.jsp");
    }
}
