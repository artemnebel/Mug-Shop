package com.example;

import core.PhotoProcessor;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.Part;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/** Reads the optional "photo" file field of the product_create.jsp and product_update.jsp forms. */
final class PhotoUpload {
    static final int MAX_MB = 10;
    static final long MAX_BYTES = MAX_MB * 1024L * 1024L;
    static final String TOO_LARGE = "The photo is too large. The limit is " + MAX_MB + " MB.";

    private PhotoUpload() {
    }

    /** The upload went over the size limit, so the request (and its form fields) could not be read. */
    static final class TooLargeException extends Exception {
    }

    /**
     * Returns the photo as a square JPEG, or null when no file was chosen.
     * When the file is not a usable image the reason is added to errors and null is returned.
     */
    static byte[] read(HttpServletRequest req, List<String> errors) throws IOException, TooLargeException {
        Part part;
        try {
            part = req.getPart("photo");
        } catch (IllegalStateException e) {
            throw new TooLargeException();
        } catch (ServletException e) {
            return null; // not a multipart form (for example the product picker)
        }
        if (part == null || part.getSize() == 0) {
            return null;
        }
        try (InputStream in = part.getInputStream()) {
            return PhotoProcessor.toSquareJpeg(in.readAllBytes());
        } catch (PhotoProcessor.BadImageException e) {
            errors.add(e.getMessage());
            return null;
        } finally {
            part.delete();
        }
    }
}
