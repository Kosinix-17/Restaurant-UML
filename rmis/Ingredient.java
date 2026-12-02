package rmis;

public class Ingredient {
    private String name;
    private String unit;
    private StockItem stockItem; // 1 <-> 1

    public Ingredient(String name, String unit, double initialQuantity, double threshold) {
        this.name = name;
        this.unit = unit;
        this.stockItem = new StockItem(initialQuantity, threshold, this);
    }

    public String getName() { return name; }
    public String getUnit() { return unit; }
    public StockItem getStockItem() { return stockItem; }
    public void setName(String name) { this.name = name; }
    public void setUnit(String unit) { this.unit = unit; }
}
