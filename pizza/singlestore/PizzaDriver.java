package pizza.singlestore;

public class PizzaDriver {
    public static void main(String[] args) {
        // Small with 3 toppings
        Pizza small3 = Pizza.builder()
                .size(Pizza.Size.SMALL)
                .pepperoni().mushrooms().onions()
                .build();

        // Medium with 6 toppings
        Pizza medium6 = Pizza.builder()
                .size(Pizza.Size.MEDIUM)
                .sausage().bacon().peppers().olives().extraCheese().spinach()
                .build();

        // Large with 9 toppings
        Pizza large9 = Pizza.builder()
                .size(Pizza.Size.LARGE)
                .chicken().beef().ham().pesto().spicyPork()
                .tomatoAndBasil().pepperoni().mushrooms().onions()
                .build();

        small3.eat();
        medium6.eat();
        large9.eat();
    }
}
