package pizza.multichain;

import java.util.*;
import java.util.stream.Collectors;

public final class Pizza {

    public enum Chain {
        PIZZA_HUT("Pizza Hut"),
        LITTLE_CAESARS("Little Caesars"),
        DOMINOS("Dominos");

        private final String label;
        Chain(String label) { this.label = label; }
        @Override public String toString() { return label; }
    }

    public enum Size { SMALL, MEDIUM, LARGE }

    public enum Topping {
        PEPPERONI("Pepperoni"),
        SAUSAGE("Sausage"),
        MUSHROOMS("Mushrooms"),
        BACON("Bacon"),
        ONIONS("Onions"),
        EXTRA_CHEESE("Extra Cheese"),
        PEPPERS("Peppers"),
        CHICKEN("Chicken"),
        OLIVES("Olives"),
        SPINACH("Spinach"),
        TOMATO_AND_BASIL("Tomato and Basil"),
        BEEF("Beef"),
        HAM("Ham"),
        PESTO("Pesto"),
        SPICY_PORK("Spicy Pork"),
        HAM_AND_PINEAPPLE("Ham and Pineapple");

        private final String label;
        Topping(String label) { this.label = label; }
        @Override public String toString() { return label; }
    }

    private final Chain chain;
    private final Size size;
    private final List<Topping> toppings;

    private Pizza(Chain chain, Size size, Collection<Topping> toppings) {
        this.chain = chain;
        this.size = size;
        this.toppings = List.copyOf(toppings); // immutable copy
    }

    public void eat() {
        String toppingsText = toppings.isEmpty()
                ? "No toppings"
                : toppings.stream().map(Object::toString).collect(Collectors.joining(", "));
        System.out.printf("[%s] %s pizza with: %s%n", chain, pretty(size), toppingsText);
    }

    private static String pretty(Size s) {
        return switch (s) {
            case SMALL -> "Small";
            case MEDIUM -> "Medium";
            case LARGE -> "Large";
        };
    }

    // Builder entry points
    public static Builder builder() { return new Builder(); }
    public static Builder hut() { return new Builder().chain(Chain.PIZZA_HUT); }
    public static Builder caesars() { return new Builder().chain(Chain.LITTLE_CAESARS); }
    public static Builder dominos() { return new Builder().chain(Chain.DOMINOS); }

    public static final class Builder {
        private Chain chain;
        private Size size;
        private final Set<Topping> toppings = new LinkedHashSet<>();

        private Builder() {}

        public Builder chain(Chain c) {
            this.chain = Objects.requireNonNull(c, "chain");
            return this;
        }

        public Builder size(Size s) {
            this.size = Objects.requireNonNull(s, "size");
            return this;
        }

        public Builder add(Topping... ts) {
            if (ts != null) for (Topping t : ts) if (t != null) toppings.add(t);
            return this;
        }
        public Builder remove(Topping... ts) {
            if (ts != null) for (Topping t : ts) toppings.remove(t);
            return this;
        }
        public Builder clearToppings() { toppings.clear(); return this; }

        // Fluent topping shortcuts
        public Builder pepperoni() { return add(Topping.PEPPERONI); }
        public Builder sausage() { return add(Topping.SAUSAGE); }
        public Builder mushrooms() { return add(Topping.MUSHROOMS); }
        public Builder bacon() { return add(Topping.BACON); }
        public Builder onions() { return add(Topping.ONIONS); }
        public Builder extraCheese() { return add(Topping.EXTRA_CHEESE); }
        public Builder peppers() { return add(Topping.PEPPERS); }
        public Builder chicken() { return add(Topping.CHICKEN); }
        public Builder olives() { return add(Topping.OLIVES); }
        public Builder spinach() { return add(Topping.SPINACH); }
        public Builder tomatoAndBasil() { return add(Topping.TOMATO_AND_BASIL); }
        public Builder beef() { return add(Topping.BEEF); }
        public Builder ham() { return add(Topping.HAM); }
        public Builder pesto() { return add(Topping.PESTO); }
        public Builder spicyPork() { return add(Topping.SPICY_PORK); }
        public Builder hamAndPineapple() { return add(Topping.HAM_AND_PINEAPPLE); }

        public Pizza build() {
            if (chain == null) throw new IllegalStateException("Chain is required.");
            if (size == null) throw new IllegalStateException("Size is required.");
            return new Pizza(chain, size, toppings);
        }
    }
}
