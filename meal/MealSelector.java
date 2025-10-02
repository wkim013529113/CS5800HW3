package meal;

public final class MealSelector {
    private final MacronutrientAbstractFactory factory;

    public MealSelector() {
        // Single Abstract Factory instance (Singleton)
        this.factory = MacronutrientFactoryProvider.getInstance();
    }

    public Meal buildFor(DietPlan plan) {
        Food c = factory.carbs().createRandom(plan);
        Food p = factory.protein().createRandom(plan);
        Food f = factory.fats().createRandom(plan);
        return new Meal(c, p, f);
    }
}
