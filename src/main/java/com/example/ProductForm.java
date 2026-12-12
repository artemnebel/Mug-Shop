package com.example;

import entity.Products;
import jakarta.servlet.http.HttpServletRequest;

import java.math.BigDecimal;
import java.util.List;

/** Reads and validates the product fields posted by product_create.jsp and product_update.jsp. */
final class ProductForm {
    private ProductForm() {
    }

    static Products read(HttpServletRequest req, List<String> errors) {
        String name = Params.text(req, "name");
        String description = Params.text(req, "description");
        String color = Params.text(req, "color");
        String sizeRaw = Params.text(req, "size");
        String priceRaw = Params.text(req, "price");

        if (name.isEmpty()) {
            errors.add("Product name is required.");
        } else if (name.length() > 60) {
            errors.add("Product name must be 60 characters or fewer.");
        }
        if (description.isEmpty()) {
            errors.add("Description is required.");
        } else if (description.length() > 255) {
            errors.add("Description must be 255 characters or fewer.");
        }
        if (color.isEmpty()) {
            errors.add("Color is required.");
        } else if (color.length() > 30) {
            errors.add("Color must be 30 characters or fewer.");
        }

        Integer size = Params.intBetween(sizeRaw, 1, 64);
        if (size == null) {
            errors.add("Size must be a whole number of ounces from 1 to 64.");
        }

        BigDecimal price = null;
        if (priceRaw.matches("\\d{1,4}(\\.\\d{1,2})?")) {
            price = new BigDecimal(priceRaw).setScale(2);
        }
        if (price == null || price.signum() <= 0) {
            errors.add("Price must be between 0.01 and 9999.99, for example 19.99.");
        }

        return new Products(0, name, description, color, size == null ? 0 : size, price);
    }
}
