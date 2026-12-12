package com.example;

import entity.Cart;
import entity.CartSummary;
import entity.ProductsDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/** Shopping cart. GET shows it; POST action=add|update|remove|clear changes it, then redirects back. */
@WebServlet("/cart")
public class CartServlet extends HttpServlet {
    private final ProductsDAO dao = new ProductsDAO();

    /** The session's cart, optionally creating it. */
    static Cart cart(HttpServletRequest req, boolean create) {
        HttpSession session = req.getSession(create);
        if (session == null) {
            return null;
        }
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null && create) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }
        return cart;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("summary", CartSummary.of(cart(req, false), dao));
        Integer added = Params.positiveInt(req.getParameter("added"));
        if (added != null) {
            dao.get(added).ifPresent(p -> req.setAttribute("added", p));
        }
        req.getRequestDispatcher("/cart.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String action = Params.text(req, "action");
        Integer id = Params.positiveInt(req.getParameter("id"));
        Integer qty = Params.intBetween(req.getParameter("qty"), 0, Cart.MAX_PER_LINE);
        Cart cart = cart(req, true);
        String target = "/cart";
        switch (action) {
            case "add":
                if (id != null && dao.get(id).isPresent()) {
                    cart.add(id, qty == null || qty == 0 ? 1 : qty);
                    target = "/cart?added=" + id;
                }
                break;
            case "update":
                if (id != null && qty != null) {
                    cart.set(id, qty);
                }
                break;
            case "remove":
                if (id != null) {
                    cart.remove(id);
                }
                break;
            case "clear":
                cart.clear();
                break;
            default:
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Unknown cart action");
                return;
        }
        resp.sendRedirect(req.getContextPath() + target);
    }
}
