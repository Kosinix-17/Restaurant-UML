package rmis;

public class PurchaseOrderLine {
    private double quantity;
    private final Ingredient ingredient; // 1

    public PurchaseOrderLine(double quantity, Ingredient ingredient) {
        this.quantity = quantity;
        this.ingredient = ingredient;
    }

    public double getQuantity() { return quantity; }
    public void setQuantity(double quantity) { this.quantity = quantity; }
    public Ingredient getIngredient() { return ingredient; }
}
