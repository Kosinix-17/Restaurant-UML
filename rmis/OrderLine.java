package rmis;

public class OrderLine {
    private int quantity;
    private LineStatus status = LineStatus.PENDING;
    private final Dish dish; // 1

    public OrderLine(Dish dish, int quantity) {
        this.dish = dish;
        this.quantity = quantity;
    }

    public double getSubtotal() { return dish.getUnitPriceInclTax() * quantity; }

    public int getQuantity() { return quantity; }
    public LineStatus getStatus() { return status; }
    public Dish getDish() { return dish; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setStatus(LineStatus status) { this.status = status; }
}
