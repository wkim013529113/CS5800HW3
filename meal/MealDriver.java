package meal;

import java.util.List;

public class MealDriver {
    public static void main(String[] args) {
        List<Customer> customers = List.of(
                new Customer("Abdallah",  DietPlan.NO_RESTRICTION),
                new Customer("Baumann",    DietPlan.PALEO),
                new Customer("Cortez",  DietPlan.VEGAN),
                new Customer("Diep",  DietPlan.NUT_ALLERGY),
                new Customer("Gaxiola",    DietPlan.VEGAN),
                new Customer("Katsumi",  DietPlan.NO_RESTRICTION)
        );

        MealSelector mealSel = new MealSelector();

        for (Customer c : customers) {
            Meal meal = mealSel.buildFor(c.plan());
            meal.eat(c);
        }
    }
}
