package pizza.singlestore;

import java.util.*;
import java.util.stream.Collectors;

public final class Pizza {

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

    private static final String CHAIN = "Pizza Hut";
    private final Size size;
    private final List<Topping> toppings;

    private Pizza(Size size, Collection<Topping> toppings) {
        this.size = size;
        this.toppings = List.copyOf(toppings);
    }

    public void eat() {
        String toppingsText = toppings.isEmpty()
                ? "No toppings"
                : toppings.stream().map(Object::toString).collect(Collectors.joining(", "));
        System.out.printf("[%s] %s pizza with: %s%n", CHAIN, pretty(size), toppingsText);
    }

    private static String pretty(Size s) {
        return switch (s) {
            case SMALL -> "Small";
            case MEDIUM -> "Medium";
            case LARGE -> "Large";
        };
    }

    public static Builder builder() { return new Builder(); }

    public static final class Builder {
        private Size size;
        private final Set<Topping> toppings = new LinkedHashSet<>();

        private Builder() {}

        public Builder size(Size size) {
            this.size = Objects.requireNonNull(size, "size");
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

        // Explicit topping shortcuts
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
            if (size == null) throw new IllegalStateException("Size is required.");
            return new Pizza(size, toppings);
        }
    }
}
