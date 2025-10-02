package meal;

public interface MacronutrientAbstractFactory {
    CarbsFactory carbs();
    ProteinFactory protein();
    FatsFactory fats();
}
