package meal;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public final class CarbsFactory implements MacronutrientFactory {
    private static final CarbsFactory INSTANCE = new CarbsFactory();
    public static CarbsFactory getInstance() { return INSTANCE; }
    private CarbsFactory() {}

    private static final List<Food> ALL = List.of(
            new SimpleFood("Cheese", Category.CARBS),
            new SimpleFood("Bread", Category.CARBS),
            new SimpleFood("Lentils", Category.CARBS),
            new SimpleFood("Pistachio", Category.CARBS)
    );

    @Override
    public Food createRandom(DietPlan plan) {
        List<Food> allowed = new ArrayList<>();
        for (Food f : ALL) {
            if (isAllowed(plan, f)) allowed.add(f);
        }
        if (allowed.isEmpty()) {
            throw new IllegalStateException("No allowed CARBS for plan " + plan);
        }
        return allowed.get(ThreadLocalRandom.current().nextInt(allowed.size()));
    }

    private boolean isAllowed(DietPlan plan, Food f) {
        String n = f.name();
        return switch (plan) {
            case NO_RESTRICTION -> true;
            case PALEO -> n.equals("Pistachio") // only pistachio for carbs
                    && !n.equals("Cheese"); // and paleo forbids dairy
            case VEGAN -> !n.equals("Cheese");   // vegan forbids dairy
            case NUT_ALLERGY -> !n.equals("Pistachio");
        };
    }
}
