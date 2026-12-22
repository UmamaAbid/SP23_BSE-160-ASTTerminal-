package shop;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Shopping cart (System Under Test).
 * All business rules live here; step definitions must stay thin.
 */
public class Cart {

    private static final Map<String, Integer> CATALOGUE = Map.of(
            "Pen", 2,
            "Notebook", 5,
            "Backpack", 40,
            "Headphones", 60
    );
    private static final int MAX_PER_ITEM = 10;

    private final Map<String, Integer> items = new LinkedHashMap<>();

    /** Adds quantity of an item, enforcing the min-1 and max-10 rules. */
    public void add(String name, int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
        if (!CATALOGUE.containsKey(name)) {
            throw new IllegalArgumentException("Invalid item");
        }
        int updated = items.getOrDefault(name, 0) + quantity;
        if (updated > MAX_PER_ITEM) {
            throw new IllegalArgumentException("Cannot have more than 10 of any one item");
        }
        items.put(name, updated);
    }

    public void remove(String name) {
        items.remove(name);
    }

    public boolean contains(String name) {
        return items.containsKey(name);
    }

    public int quantityOf(String name) {
        return items.getOrDefault(name, 0);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public int subtotal() {
        int total = 0;
        for (Map.Entry<String, Integer> e : items.entrySet()) {
            total += CATALOGUE.get(e.getKey()) * e.getValue();
        }
        return total;
    }

    /** Applies a discount code to the subtotal. Unknown codes are rejected. */
    public double discountedSubtotal(String code) {
        int subtotal = subtotal();
        if (code == null || code.isBlank()) {
            return subtotal;
        }
        switch (code) {
            case "SAVE10":
                return subtotal * 0.90;
            case "SAVE20":
                return subtotal >= 100 ? subtotal * 0.80 : subtotal;
            default:
                throw new IllegalArgumentException("Invalid code");
        }
    }

    /** $5 shipping, free when the discounted subtotal is $50 or more. */
    public double shipping(double discountedSubtotal) {
        return discountedSubtotal >= 50 ? 0.0 : 5.0;
    }

    public double total() {
        return subtotal() + shipping(subtotal());
    }

    public double total(String code) {
        double discounted = discountedSubtotal(code);
        return discounted + shipping(discounted);
    }
}
