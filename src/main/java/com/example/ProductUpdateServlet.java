package com.example;

import core.MugArt;
import core.MugPhotos;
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
import java.util.Optional;

/**
 * CRUD - Update. product_update.jsp POSTs here twice: action=load to pick a product,
 * then action=update to UPDATE its row in the product table (and optionally replace or remove its photo).
 */
@WebServlet("/product_update")
@MultipartConfig(fileSizeThreshold = 1024 * 1024, maxFileSize = PhotoUpload.MAX_BYTES, maxRequestSize = PhotoUpload.MAX_BYTES + 1024 * 1024)
public class ProductUpdateServlet extends HttpServlet {
    private final ProductsDAO dao = new ProductsDAO();
    private final ProductPhotoDAO photos = new ProductPhotoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        show(req, resp, req.getParameter("id"));
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<String> errors = new ArrayList<>();
        byte[] photo;
        try {
            photo = PhotoUpload.read(req, errors);
        } catch (PhotoUpload.TooLargeException e) {
            req.setAttribute("errors", List.of(PhotoUpload.TOO_LARGE + " Choose the product again and use a smaller photo."));
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            show(req, resp, null);
            return;
        }
        if (!"update".equals(Params.text(req, "action"))) {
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
        Products changed = ProductForm.read(req, errors);
        if (!errors.isEmpty()) {
            if (photo != null) {
                errors.add("Please choose the photo again. It wasn't saved because of the problems above.");
            }
            req.setAttribute("errors", errors);
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            show(req, resp, String.valueOf(id));
            return;
        }
        changed.setId(id);
        dao.update(changed);
        if (photo != null) {
            photos.save(id, photo);
        } else if ("1".equals(req.getParameter("removePhoto"))) {
            photos.delete(id);
        }
        resp.sendRedirect(req.getContextPath() + "/product_read?msg=updated&id=" + id);
    }

    private void show(HttpServletRequest req, HttpServletResponse resp, String idRaw) throws ServletException, IOException {
        if (idRaw != null && !idRaw.isBlank()) {
            Integer id = Params.positiveInt(idRaw);
            Optional<Products> product = id == null ? Optional.empty() : dao.get(id);
            if (product.isPresent()) {
                boolean uploaded = photos.exists(id);
                req.setAttribute("product", product.get());
                req.setAttribute("hasUploadedPhoto", uploaded);
                req.setAttribute("hasPhoto", uploaded || MugPhotos.exists(getServletContext(), id));
            } else if (req.getAttribute("errors") == null) {
                req.setAttribute("errors", List.of("No product with ID " + (id == null ? "?" : id) + "."));
            }
        }
        req.setAttribute("products", dao.getAll());
        req.setAttribute("palette", MugArt.paletteNames());
        req.setAttribute("maxPhotoBytes", PhotoUpload.MAX_BYTES);
        req.getRequestDispatcher("/product_update.jsp").forward(req, resp);
    }
}
