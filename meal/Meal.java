package meal;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public final class Meal {
    private final Food carbs;
    private final Food protein;
    private final Food fats;

    public Meal(Food carbs, Food protein, Food fats) {
        this.carbs = carbs;
        this.protein = protein;
        this.fats = fats;
    }

    public void eat(Customer customer) {
        String items = Stream.of(carbs, protein, fats)
                .map(Food::name)
                .collect(Collectors.joining(", "));
        System.out.printf("[%s | %s] Meal: %s%n",
                customer.name(), customer.plan(), items);
    }
}
