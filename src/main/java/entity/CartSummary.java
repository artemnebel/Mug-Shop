package entity;

import core.Money;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Priced view of a cart: its lines, the number of mugs and the order total. */
public class CartSummary implements Serializable {
    private static final long serialVersionUID = 2L;

    private final List<CartLine> lines;
    private final int count;
    private final BigDecimal total;

    private CartSummary(List<CartLine> lines) {
        this.lines = Collections.unmodifiableList(lines);
        this.count = lines.stream().mapToInt(CartLine::getQuantity).sum();
        this.total = lines.stream().map(CartLine::getLineTotal).reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP);
    }

    /** Prices the cart from the database. Products deleted since they were added are dropped from the cart. */
    public static CartSummary of(Cart cart, ProductsDAO dao) {
        List<CartLine> lines = new ArrayList<>();
        if (cart != null) {
            for (Map.Entry<Integer, Integer> e : cart.snapshot().entrySet()) {
                Optional<Products> p = dao.get(e.getKey());
                if (p.isPresent()) {
                    lines.add(new CartLine(p.get(), e.getValue()));
                } else {
                    cart.remove(e.getKey());
                }
            }
        }
        return new CartSummary(lines);
    }

    public List<CartLine> getLines() {
        return lines;
    }

    public boolean isEmpty() {
        return lines.isEmpty();
    }

    public int getCount() {
        return count;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public String getTotalLabel() {
        return Money.format(total);
    }
}
