-- Photos uploaded in the admin (Create / Update product). One JPEG per product,
-- stored in the database so it survives redeploys. Deleting a product deletes its photo.
CREATE TABLE product_photo (
    product_id INT NOT NULL PRIMARY KEY,
    photo_data BLOB(16M) NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    CONSTRAINT fk_product_photo_product FOREIGN KEY (product_id)
        REFERENCES product (product_id) ON DELETE CASCADE
);
