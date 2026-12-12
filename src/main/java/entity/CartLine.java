package entity;

import core.Money;

import java.io.Serializable;
import java.math.BigDecimal;

/** One product and its quantity in the cart or an order. */
public class CartLine implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Products product;
    private final int quantity;

    public CartLine(Products product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Products getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getLineTotal() {
        return product.getPrice().multiply(BigDecimal.valueOf(quantity));
    }

    public String getLineTotalLabel() {
        return Money.format(getLineTotal());
    }
}
