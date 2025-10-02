package meal;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public final class ProteinFactory implements MacronutrientFactory {
    private static final ProteinFactory INSTANCE = new ProteinFactory();
    public static ProteinFactory getInstance() { return INSTANCE; }
    private ProteinFactory() {}

    private static final List<Food> ALL = List.of(
            new SimpleFood("Fish", Category.PROTEIN),
            new SimpleFood("Chicken", Category.PROTEIN),
            new SimpleFood("Beef", Category.PROTEIN),
            new SimpleFood("Tofu", Category.PROTEIN)
    );

    @Override
    public Food createRandom(DietPlan plan) {
        List<Food> allowed = new ArrayList<>();
        for (Food f : ALL) {
            if (isAllowed(plan, f)) allowed.add(f);
        }
        if (allowed.isEmpty()) {
            throw new IllegalStateException("No allowed PROTEIN for plan " + plan);
        }
        return allowed.get(ThreadLocalRandom.current().nextInt(allowed.size()));
    }

    private boolean isAllowed(DietPlan plan, Food f) {
        String n = f.name();
        return switch (plan) {
            case NO_RESTRICTION -> true;
            case PALEO -> !n.equals("Tofu"); // no tofu
            case VEGAN -> !Set.of("Fish", "Chicken", "Beef").contains(n); // no meat
            case NUT_ALLERGY -> true;
        };
    }
}
