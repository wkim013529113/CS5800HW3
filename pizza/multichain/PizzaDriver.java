package pizza.multichain;

public class PizzaDriver {
    public static void main(String[] args) {
        // ---- Pizza Hut ----
        Pizza hutLarge3 = Pizza.hut()
                .size(Pizza.Size.LARGE)
                .pepperoni().mushrooms().onions()
                .build();

        Pizza hutSmall2 = Pizza.hut()
                .size(Pizza.Size.SMALL)
                .sausage().extraCheese()
                .build();

        // ---- Little Caesars ----
        Pizza caesarsMed8 = Pizza.caesars()
                .size(Pizza.Size.MEDIUM)
                .pepperoni().sausage().mushrooms().bacon()
                .onions().peppers().olives().extraCheese()
                .build();

        Pizza caesarsSmall6 = Pizza.caesars()
                .size(Pizza.Size.SMALL)
                .chicken().spinach().tomatoAndBasil().pesto().ham().beef()
                .build();

        // ---- Dominos ----
        Pizza dominosSmall1 = Pizza.dominos()
                .size(Pizza.Size.SMALL)
                .hamAndPineapple()
                .build();

        Pizza dominosLarge3 = Pizza.dominos()
                .size(Pizza.Size.LARGE)
                .spicyPork().pepperoni().olives()
                .build();

        // ---- Eat them all ----
        hutLarge3.eat();
        hutSmall2.eat();
        caesarsMed8.eat();
        caesarsSmall6.eat();
        dominosSmall1.eat();
        dominosLarge3.eat();
    }
}
