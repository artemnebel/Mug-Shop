package entity;

import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;

/** A shopper's cart, kept in their HTTP session: product_id -> quantity. */
public class Cart implements Serializable {
    private static final long serialVersionUID = 1L;
    public static final int MAX_PER_LINE = 99;

    private final LinkedHashMap<Integer, Integer> items = new LinkedHashMap<>();

    public synchronized void add(int productId, int quantity) {
        int qty = Math.max(1, Math.min(MAX_PER_LINE, quantity));
        items.merge(productId, qty, (a, b) -> Math.min(MAX_PER_LINE, a + b));
    }

    /** Sets a line's quantity; 0 removes the line. */
    public synchronized void set(int productId, int quantity) {
        if (quantity <= 0) {
            items.remove(productId);
        } else if (items.containsKey(productId)) {
            items.put(productId, Math.min(MAX_PER_LINE, quantity));
        }
    }

    public synchronized void remove(int productId) {
        items.remove(productId);
    }

    public synchronized void clear() {
        items.clear();
    }

    /** Total number of mugs in the cart (shown on the cart badge). */
    public synchronized int getCount() {
        return items.values().stream().mapToInt(Integer::intValue).sum();
    }

    public synchronized Map<Integer, Integer> snapshot() {
        return new LinkedHashMap<>(items);
    }
}
