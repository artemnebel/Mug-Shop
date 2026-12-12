package com.example;

import entity.Products;
import entity.ProductsDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

/**
 * CRUD - Delete. product_delete.jsp POSTs here twice: action=load to preview a product,
 * then action=delete to DELETE its row from the product table.
 */
@WebServlet("/product_delete")
public class ProductDeleteServlet extends HttpServlet {
    private final ProductsDAO dao = new ProductsDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        show(req, resp, req.getParameter("id"));
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!"delete".equals(Params.text(req, "action"))) {
            show(req, resp, req.getParameter("id"));
            return;
        }
        Integer id = Params.positiveInt(req.getParameter("id"));
        Optional<Products> existing = id == null ? Optional.empty() : dao.get(id);
        if (existing.isEmpty()) {
            req.setAttribute("errors", List.of("That product no longer exists."));
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            show(req, resp, null);
            return;
        }
        dao.delete(existing.get());
        resp.sendRedirect(req.getContextPath() + "/product_read?msg=deleted&id=" + id);
    }

    private void show(HttpServletRequest req, HttpServletResponse resp, String idRaw) throws ServletException, IOException {
        if (idRaw != null && !idRaw.isBlank()) {
            Integer id = Params.positiveInt(idRaw);
            Optional<Products> product = id == null ? Optional.empty() : dao.get(id);
            if (product.isPresent()) {
                req.setAttribute("product", product.get());
            } else {
                req.setAttribute("errors", List.of("No product with ID " + (id == null ? "?" : id) + "."));
            }
        }
        req.setAttribute("products", dao.getAll());
        req.getRequestDispatcher("/product_delete.jsp").forward(req, resp);
    }
}
