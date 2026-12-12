package com.example;

import core.MugArt;
import core.MugPhotos;
import entity.ProductPhotoDAO;
import entity.Products;
import entity.ProductsDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Optional;

/**
 * Mug pictures. /mug-image?id=7 serves, in order of preference:
 * the photo uploaded in the admin (product_photo table), the built-in photo (images/mugs/7.jpg),
 * or an SVG drawing of the mug.
 */
@WebServlet("/mug-image")
public class MugImageServlet extends HttpServlet {
    private final ProductsDAO dao = new ProductsDAO();
    private final ProductPhotoDAO photos = new ProductPhotoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer id = Params.positiveInt(req.getParameter("id"));
        if (id == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        // Browsers may keep a copy but must check back, so a new photo shows up right away.
        resp.setHeader("Cache-Control", "no-cache");
        resp.setHeader("X-Content-Type-Options", "nosniff");

        Optional<ProductPhotoDAO.Photo> uploaded = photos.get(id);
        if (uploaded.isPresent()) {
            sendUploaded(req, resp, uploaded.get());
            return;
        }
        Optional<Products> product = dao.get(id);
        if (product.isEmpty()) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        if (MugPhotos.exists(getServletContext(), id)) {
            req.getRequestDispatcher(MugPhotos.path(id)).forward(req, resp);
            return;
        }
        Products p = product.get();
        resp.setContentType("image/svg+xml;charset=UTF-8");
        resp.setHeader("Content-Security-Policy", "default-src 'none'; style-src 'unsafe-inline'");
        resp.getWriter().write(MugArt.svg(p.getName(), p.getColor(), p.getSize()));
    }

    private static void sendUploaded(HttpServletRequest req, HttpServletResponse resp, ProductPhotoDAO.Photo photo)
            throws IOException {
        // An ETag (not a date) so switching between uploaded and built-in photos never shows a stale copy.
        String etag = "\"upload-" + photo.updatedAt() + "\"";
        resp.setHeader("ETag", etag);
        String ifNoneMatch = req.getHeader("If-None-Match");
        if (ifNoneMatch != null && ifNoneMatch.contains(etag)) {
            resp.setStatus(HttpServletResponse.SC_NOT_MODIFIED);
            return;
        }
        resp.setContentType("image/jpeg");
        resp.setContentLength(photo.jpeg().length);
        resp.getOutputStream().write(photo.jpeg());
    }
}
