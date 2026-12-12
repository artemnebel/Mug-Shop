package com.example;

import entity.Products;
import entity.ProductsDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/** Product detail page for one mug, plus a few related mugs. */
@WebServlet("/mug")
public class MugServlet extends HttpServlet {
    private final ProductsDAO dao = new ProductsDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer id = Params.positiveInt(req.getParameter("id"));
        Optional<Products> found = id == null ? Optional.empty() : dao.get(id);
        if (found.isEmpty()) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Mug not found");
            return;
        }
        Products mug = found.get();
        List<Products> related = dao.getAll().stream()
                .filter(o -> o.getId() != mug.getId())
                .sorted(Comparator.comparingInt((Products o) -> o.getSize() == mug.getSize() ? 0 : 1)
                        .thenComparingInt(o -> Math.abs(o.getId() - mug.getId())))
                .limit(4)
                .collect(Collectors.toList());
        req.setAttribute("product", mug);
        req.setAttribute("related", related);
        req.getRequestDispatcher("/mug.jsp").forward(req, resp);
    }
}
