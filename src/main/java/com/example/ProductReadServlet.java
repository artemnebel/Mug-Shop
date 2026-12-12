package com.example;

import entity.Products;
import entity.ProductsDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

/**
 * CRUD - Read. GET lists every product. The search form on product_read.jsp POSTs here
 * to SELECT one product by product_id, or products matching a keyword.
 */
@WebServlet("/product_read")
public class ProductReadServlet extends HttpServlet {
    private final ProductsDAO dao = new ProductsDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer id = Params.positiveInt(req.getParameter("id"));
        String msg = Params.text(req, "msg");
        if (id != null) {
            switch (msg) {
                case "created":
                    req.setAttribute("message", "Product #" + id + " was created.");
                    break;
                case "updated":
                    req.setAttribute("message", "Product #" + id + " was updated.");
                    break;
                case "deleted":
                    req.setAttribute("message", "Product #" + id + " was deleted.");
                    break;
                default:
                    break;
            }
        }
        req.setAttribute("products", dao.getAll());
        req.getRequestDispatcher("/product_read.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String mode = Params.text(req, "mode");
        String idRaw = Params.text(req, "id");
        String keyword = Params.text(req, "keyword");
        List<Products> products;

        if ("all".equals(mode) || (idRaw.isEmpty() && keyword.isEmpty())) {
            products = dao.getAll();
        } else if (!idRaw.isEmpty()) {
            Integer id = Params.positiveInt(idRaw);
            if (id == null) {
                req.setAttribute("errors", List.of("Product ID must be a positive whole number."));
                products = Collections.emptyList();
            } else {
                products = dao.get(id).map(List::of).orElse(Collections.emptyList());
            }
            req.setAttribute("searchId", idRaw);
            req.setAttribute("keyword", keyword);
        } else {
            products = keyword.length() > 60 ? Collections.emptyList() : dao.search(keyword);
            req.setAttribute("keyword", keyword);
        }
        req.setAttribute("searched", !"all".equals(mode) && !(idRaw.isEmpty() && keyword.isEmpty()));
        req.setAttribute("products", products);
        req.getRequestDispatcher("/product_read.jsp").forward(req, resp);
    }
}
