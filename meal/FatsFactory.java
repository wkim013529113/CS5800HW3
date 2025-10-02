package meal;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public final class FatsFactory implements MacronutrientFactory {
    private static final FatsFactory INSTANCE = new FatsFactory();
    public static FatsFactory getInstance() { return INSTANCE; }
    private FatsFactory() {}

    private static final List<Food> ALL = List.of(
            new SimpleFood("Avocado", Category.FATS),
            new SimpleFood("Sour cream", Category.FATS),
            new SimpleFood("Tuna", Category.FATS),
            new SimpleFood("Peanuts", Category.FATS)
    );

    @Override
    public Food createRandom(DietPlan plan) {
        List<Food> allowed = new ArrayList<>();
        for (Food f : ALL) {
            if (isAllowed(plan, f)) allowed.add(f);
        }
        if (allowed.isEmpty()) {
            throw new IllegalStateException("No allowed FATS for plan " + plan);
        }
        return allowed.get(ThreadLocalRandom.current().nextInt(allowed.size()));
    }

    private boolean isAllowed(DietPlan plan, Food f) {
        String n = f.name();
        return switch (plan) {
            case NO_RESTRICTION -> true;
            case PALEO -> !n.equals("Sour cream"); // no dairy
            case VEGAN -> !Set.of("Sour cream", "Tuna").contains(n); // no dairy + no meat (tuna)
            case NUT_ALLERGY -> !n.equals("Peanuts");
        };
    }
}
