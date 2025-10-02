package meal;

/**
 * Singleton Abstract Factory that vends the three macronutrient factories.
 * Each concrete factory is itself a Singleton.
 */
public final class MacronutrientFactoryProvider implements MacronutrientAbstractFactory {
    private static final MacronutrientFactoryProvider INSTANCE = new MacronutrientFactoryProvider();
    public static MacronutrientFactoryProvider getInstance() { return INSTANCE; }
    private MacronutrientFactoryProvider() {}

    @Override public CarbsFactory carbs()   { return CarbsFactory.getInstance(); }
    @Override public ProteinFactory protein(){ return ProteinFactory.getInstance(); }
    @Override public FatsFactory fats()     { return FatsFactory.getInstance(); }
}
