package entity;

import core.Money;
import core.MugArt;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * One row of the Derby "product" table: a mug for sale.
 * <pre>
 * product_id          INT (identity, primary key)
 * product_name        VARCHAR(60)
 * product_description VARCHAR(255)
 * product_color       VARCHAR(30)
 * product_size        INT            capacity in US fluid ounces
 * product_price       DECIMAL(10,2)  US dollars
 * </pre>
 */
public class Products implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String name;
    private String description;
    private String color;
    private int size;
    private BigDecimal price;

    public Products() {
    }

    public Products(int id, String name, String description, String color, int size, BigDecimal price) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.color = color;
        this.size = size;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    /** Size for display, e.g. "12 oz". */
    public String getSizeLabel() {
        return size + " oz";
    }

    /** Price for display, e.g. "$24.00". */
    public String getPriceLabel() {
        return Money.format(price);
    }

    /** Hex color used for swatches and the mug illustration. */
    public String getColorHex() {
        return MugArt.colorHex(color);
    }

    /** Pale background tint that matches the mug color. */
    public String getTintHex() {
        return MugArt.tint(getColorHex());
    }

    @Override
    public String toString() {
        return "Products{id=" + id + ", name=" + name + ", description=" + description + ", color=" + color
                + ", size=" + size + ", price=" + price + '}';
    }
}
