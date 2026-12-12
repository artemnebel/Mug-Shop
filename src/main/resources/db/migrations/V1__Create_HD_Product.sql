-- The store's product table. Each row is one mug for sale.
-- product_size is the mug's capacity in US fluid ounces; product_price is in US dollars.
CREATE TABLE product (
    product_id          INT GENERATED ALWAYS AS IDENTITY (START WITH 1, INCREMENT BY 1) PRIMARY KEY,
    product_name        VARCHAR(60)   NOT NULL,
    product_description VARCHAR(255)  NOT NULL,
    product_color       VARCHAR(30)   NOT NULL,
    product_size        INT           NOT NULL CHECK (product_size > 0),
    product_price       DECIMAL(10,2) NOT NULL CHECK (product_price >= 0)
);
