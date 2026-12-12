package entity;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;

/** A placed order, shown on the confirmation page. (Demo store: orders are not saved to the database.) */
public class Order implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String number;
    private final String customerName;
    private final String email;
    private final String address;
    private final CartSummary summary;
    private final String placedAt;

    public Order(String customerName, String email, String address, CartSummary summary) {
        LocalDateTime now = LocalDateTime.now();
        this.number = "MS-" + now.format(DateTimeFormatter.ofPattern("yyMMdd"))
                + "-" + ThreadLocalRandom.current().nextInt(1000, 10000);
        this.customerName = customerName;
        this.email = email;
        this.address = address;
        this.summary = summary;
        this.placedAt = now.format(DateTimeFormatter.ofPattern("MMMM d, yyyy 'at' h:mm a", Locale.US));
    }

    public String getNumber() {
        return number;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }

    public CartSummary getSummary() {
        return summary;
    }

    public String getPlacedAt() {
        return placedAt;
    }
}
