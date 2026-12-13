
import java.util.*;

public class Burger {
    private String burgerName;
    private ArrayList<Ingredient> ingredients;

    public Burger(String burgerName) {
        this.burgerName = burgerName;
        ingredients = new ArrayList<>();
    }

    public void addIngredient(Ingredient ingredient) {
        if (!containsIngredient(ingredient.getName())) {
            ingredients.add(ingredient);
        }
    }

    public boolean removeIngredient(Ingredient ingredient) {
        if (ingredient.isRequired()) {
            return false;
        }

        return ingredients.remove(ingredient);
    }

    public boolean containsIngredient(String name) {
        for (Ingredient ingredient : ingredients) {
            if (ingredient.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    public double calculatePrice() {
        double total = 0;

        for (Ingredient ingredient : ingredients) {
            total += ingredient.getPrice();
        }

        return total;
    }

    public int calculateCalories() {
        int total = 0;

        for (Ingredient ingredient : ingredients) {
            total += ingredient.getCalories();
        }

        return total;
    }

    public String getBurgerName() {
        return burgerName;
    }

    public ArrayList<Ingredient> getIngredients() {
        return new ArrayList<>(ingredients);
    }

    public String getBurgerInfo() {
        StringBuilder info = new StringBuilder();

        for (Ingredient ingredient : ingredients) {
            info.append("- ")
                .append(ingredient.getName())
                .append("\n");
        }

        return info.toString();
    }
}
