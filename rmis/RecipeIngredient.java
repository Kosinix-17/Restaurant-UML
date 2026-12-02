package rmis;

public class RecipeIngredient {
    private double quantityNeeded;
    private final Ingredient ingredient; // 1

    public RecipeIngredient(Ingredient ingredient, double quantityNeeded) {
        this.ingredient = ingredient;
        this.quantityNeeded = quantityNeeded;
    }

    public double getQuantityNeeded() { return quantityNeeded; }
    public void setQuantityNeeded(double quantityNeeded) { this.quantityNeeded = quantityNeeded; }
    public Ingredient getIngredient() { return ingredient; }
}
