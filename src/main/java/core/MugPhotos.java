package core;

import jakarta.servlet.ServletContext;

import java.net.MalformedURLException;

/**
 * Product photos live in the web app at /images/mugs/{product_id}.jpg.
 * Products without a photo (for example new ones made in the admin) fall back to the MugArt illustration.
 */
public final class MugPhotos {
    private MugPhotos() {
    }

    public static String path(int productId) {
        return "/images/mugs/" + productId + ".jpg";
    }

    public static boolean exists(ServletContext context, int productId) {
        try {
            return context.getResource(path(productId)) != null;
        } catch (MalformedURLException e) {
            return false;
        }
    }
}
