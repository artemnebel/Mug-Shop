package core;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

/** Formats prices as US dollars, e.g. $1,024.50. */
public final class Money {
    private Money() {
    }

    public static String format(BigDecimal amount) {
        if (amount == null) {
            return "";
        }
        return NumberFormat.getCurrencyInstance(Locale.US).format(amount);
    }
}
