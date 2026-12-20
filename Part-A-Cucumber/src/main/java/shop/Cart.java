package shop;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;

public class Cart {

    private static final Map<String, BigDecimal> CATALOGUE = Map.of(
        "Pen", new BigDecimal("2.00"),
        "Notebook", new BigDecimal("5.00"),
        "Backpack", new BigDecimal("40.00"),
        "Headphones", new BigDecimal("60.00")
    );

    private static final BigDecimal ZERO = new BigDecimal("0.00");

    private final Map<String, Integer> quantities = new HashMap<>();

    private String discountCode;

    public void addItem(String item, int quantity) {

        if (quantity < 1) {
            throw new IllegalArgumentException(
                "Quantity must be at least 1"
            );
        }

        if (!CATALOGUE.containsKey(item)) {
            throw new IllegalArgumentException("Unknown item");
        }

        if ((long) getQuantity(item) + quantity > 10) {
            throw new IllegalArgumentException(
                "Maximum quantity is 10"
            );
        }

        quantities.merge(item, quantity, Integer::sum);
    }

    public void removeItem(String item) {
        quantities.remove(item);
    }

    public int getQuantity(String item) {
        return quantities.getOrDefault(item, 0);
    }

    public boolean containsItem(String item) {
        return quantities.containsKey(item);
    }

    public BigDecimal getSubtotal() {

        BigDecimal subtotal = ZERO;

        for (Map.Entry<String, Integer> entry
                : quantities.entrySet()) {

            subtotal = subtotal.add(
                CATALOGUE.get(entry.getKey())
                    .multiply(
                        BigDecimal.valueOf(entry.getValue())
                    )
            );
        }

        return subtotal;
    }

    public void applyDiscount(String code) {

        if (!"SAVE10".equals(code) &&
            !"SAVE20".equals(code)) {

            throw new IllegalArgumentException("Invalid code");
        }

        discountCode = code;
    }

    public BigDecimal getDiscountedSubtotal() {

        BigDecimal subtotal = getSubtotal();
        BigDecimal rate = ZERO;

        if ("SAVE10".equals(discountCode)) {

            rate = new BigDecimal("0.10");

        } else if ("SAVE20".equals(discountCode) &&
                   subtotal.compareTo(
                       new BigDecimal("100.00")
                   ) >= 0) {

            rate = new BigDecimal("0.20");
        }

        return subtotal
            .multiply(BigDecimal.ONE.subtract(rate))
            .setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal getShipping() {

        if (quantities.isEmpty() ||
            getDiscountedSubtotal().compareTo(
                new BigDecimal("50.00")
            ) >= 0) {

            return ZERO;
        }

        return new BigDecimal("5.00");
    }

    public BigDecimal getTotal() {

        return getDiscountedSubtotal().add(getShipping());
    }
}