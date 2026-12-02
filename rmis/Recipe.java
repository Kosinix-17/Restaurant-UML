package rmis;

import java.util.ArrayList;
import java.util.List;

public class Recipe {
    private String instructions;
    private final List<RecipeIngredient> ingredients = new ArrayList<>(); // 1..*

    public Recipe(String instructions) { this.instructions = instructions; }

    public void addIngredient(Ingredient ingredient, double quantityNeeded) {
        ingredients.add(new RecipeIngredient(ingredient, quantityNeeded));
    }

    public String getInstructions() { return instructions; }
    public void setInstructions(String instructions) { this.instructions = instructions; }
    public List<RecipeIngredient> getIngredients() { return ingredients; }
}
