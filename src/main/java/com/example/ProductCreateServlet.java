package com.example;

import core.MugArt;
import entity.ProductPhotoDAO;
import entity.Products;
import entity.ProductsDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * CRUD - Create. GET shows product_create.jsp; its form POSTs here to INSERT a row into the product table,
 * plus an optional photo into product_photo.
 */
@WebServlet("/product_create")
@MultipartConfig(fileSizeThreshold = 1024 * 1024, maxFileSize = PhotoUpload.MAX_BYTES, maxRequestSize = PhotoUpload.MAX_BYTES + 1024 * 1024)
public class ProductCreateServlet extends HttpServlet {
    private final ProductsDAO dao = new ProductsDAO();
    private final ProductPhotoDAO photos = new ProductPhotoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        show(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<String> errors = new ArrayList<>();
        byte[] photo;
        try {
            photo = PhotoUpload.read(req, errors);
        } catch (PhotoUpload.TooLargeException e) {
            fail(req, resp, List.of(PhotoUpload.TOO_LARGE));
            return;
        }
        Products product = ProductForm.read(req, errors);
        if (!errors.isEmpty()) {
            if (photo != null) {
                errors.add("Please choose the photo again. It wasn't saved because of the problems above.");
            }
            fail(req, resp, errors);
            return;
        }
        dao.insert(product);
        if (photo != null) {
            photos.save(product.getId(), photo);
        }
        resp.sendRedirect(req.getContextPath() + "/product_read?msg=created&id=" + product.getId());
    }

    private void fail(HttpServletRequest req, HttpServletResponse resp, List<String> errors) throws ServletException, IOException {
        req.setAttribute("errors", errors);
        resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        show(req, resp);
    }

    private void show(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("palette", MugArt.paletteNames());
        req.setAttribute("maxPhotoBytes", PhotoUpload.MAX_BYTES);
        req.getRequestDispatcher("/product_create.jsp").forward(req, resp);
    }
}
