package rmis;

public class StockItem {
    private double quantity;
    private double threshold;
    private final Ingredient ingredient;

    public StockItem(double quantity, double threshold, Ingredient ingredient) {
        this.quantity = quantity;
        this.threshold = threshold;
        this.ingredient = ingredient;
    }

    public void add(double qty) {
        if (qty < 0) throw new IllegalArgumentException("Quantité négative");
        quantity += qty;
    }

    public void deduct(double qty) {
        if (qty < 0) throw new IllegalArgumentException("Quantité négative");
        if (qty > quantity) throw new IllegalStateException("Stock insuffisant pour " + ingredient.getName());
        quantity -= qty;
    }

    public boolean isLow() { return quantity <= threshold; }

    public double getQuantity() { return quantity; }
    public double getThreshold() { return threshold; }
    public Ingredient getIngredient() { return ingredient; }
    public void setThreshold(double threshold) { this.threshold = threshold; }
}
