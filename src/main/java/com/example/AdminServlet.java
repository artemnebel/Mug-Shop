package com.example;

import core.Money;
import entity.Products;
import entity.ProductsDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Locale;

/** Admin dashboard: product stats and links to the four CRUD pages. */
@WebServlet("/admin")
public class AdminServlet extends HttpServlet {
    private final ProductsDAO dao = new ProductsDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Products> all = dao.getAll();
        IntSummaryStatistics sizes = all.stream().mapToInt(Products::getSize).summaryStatistics();
        BigDecimal sum = all.stream().map(Products::getPrice).reduce(BigDecimal.ZERO, BigDecimal::add);

        List<Products> recent = new ArrayList<>(all.subList(Math.max(0, all.size() - 5), all.size()));
        Collections.reverse(recent);

        req.setAttribute("products", all);
        req.setAttribute("recent", recent);
        req.setAttribute("colorCount", all.stream().map(p -> p.getColor().toLowerCase(Locale.ROOT)).distinct().count());
        req.setAttribute("sizeRange", all.isEmpty() ? "-" : sizes.getMin() + "-" + sizes.getMax() + " oz");
        req.setAttribute("averagePrice", all.isEmpty() ? "-"
                : Money.format(sum.divide(BigDecimal.valueOf(all.size()), 2, RoundingMode.HALF_UP)));
        req.getRequestDispatcher("/admin.jsp").forward(req, resp);
    }
}
