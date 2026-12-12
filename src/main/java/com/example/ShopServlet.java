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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeSet;
import java.util.stream.Collectors;

/** Public storefront (home page): every mug, with search, color, size and sort filters. */
@WebServlet(urlPatterns = {"", "/shop"})
public class ShopServlet extends HttpServlet {
    private final ProductsDAO dao = new ProductsDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Products> all = dao.getAll();
        String q = Params.text(req, "q");
        String color = Params.text(req, "color");
        Integer size = Params.positiveInt(req.getParameter("size"));
        String sort = Params.text(req, "sort");
        String needle = q.toLowerCase(Locale.ROOT);

        List<Products> mugs = all.stream()
                .filter(p -> color.isEmpty() || p.getColor().equalsIgnoreCase(color))
                .filter(p -> size == null || p.getSize() == size)
                .filter(p -> needle.isEmpty() || (p.getName() + " " + p.getDescription() + " " + p.getColor())
                        .toLowerCase(Locale.ROOT).contains(needle))
                .sorted(comparator(sort))
                .collect(Collectors.toList());

        Map<String, String> colors = new LinkedHashMap<>();
        all.stream()
                .sorted(Comparator.comparing((Products p) -> p.getColor().toLowerCase(Locale.ROOT)))
                .forEach(p -> colors.putIfAbsent(p.getColor(), p.getColorHex()));
        TreeSet<Integer> sizes = all.stream().map(Products::getSize).collect(Collectors.toCollection(TreeSet::new));

        req.setAttribute("mugs", mugs);
        req.setAttribute("allCount", all.size());
        req.setAttribute("featured", all.subList(0, Math.min(3, all.size())));
        req.setAttribute("colors", colors);
        req.setAttribute("sizes", sizes);
        req.setAttribute("minSize", sizes.isEmpty() ? null : sizes.first());
        req.setAttribute("maxSize", sizes.isEmpty() ? null : sizes.last());
        req.setAttribute("q", q);
        req.setAttribute("selColor", color);
        req.setAttribute("selSize", size);
        req.setAttribute("sort", sort);
        req.getRequestDispatcher("/index.jsp").forward(req, resp);
    }

    private static Comparator<Products> comparator(String sort) {
        switch (sort) {
            case "price-asc":
                return Comparator.comparing(Products::getPrice).thenComparingInt(Products::getId);
            case "price-desc":
                return Comparator.comparing(Products::getPrice).reversed().thenComparingInt(Products::getId);
            case "size-asc":
                return Comparator.comparingInt(Products::getSize).thenComparingInt(Products::getId);
            case "size-desc":
                return Comparator.comparingInt(Products::getSize).reversed().thenComparingInt(Products::getId);
            case "name":
                return Comparator.comparing((Products p) -> p.getName().toLowerCase(Locale.ROOT));
            default:
                return Comparator.comparingInt(Products::getId);
        }
    }
}
