package rmis;

import java.time.LocalDateTime;

public class Waste {
    private double quantity;
    private LocalDateTime date;
    private String reason;
    private final Ingredient ingredient;       // 1
    private final KitchenAssistant declaredBy; // 1

    public Waste(double quantity, LocalDateTime date, String reason, Ingredient ingredient, KitchenAssistant declaredBy) {
        this.quantity = quantity;
        this.date = date;
        this.reason = reason;
        this.ingredient = ingredient;
        this.declaredBy = declaredBy;
    }

    public double getQuantity() { return quantity; }
    public LocalDateTime getDate() { return date; }
    public String getReason() { return reason; }
    public Ingredient getIngredient() { return ingredient; }
    public KitchenAssistant getDeclaredBy() { return declaredBy; }
}
