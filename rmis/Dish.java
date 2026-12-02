package rmis;

public class Dish {
    private String name;
    private double price;
    private double vatRate;   // ex. 0.10 pour 10 %
    private double discount;  // ex. 0.05 pour 5 %
    private Recipe recipe;    // 1 <-> 1

    public Dish(String name, double price, double vatRate, double discount, Recipe recipe) {
        this.name = name;
        this.price = price;
        this.vatRate = vatRate;
        this.discount = discount;
        this.recipe = recipe;
    }

    /** Prix TTC après remise. */
    public double getUnitPriceInclTax() { return price * (1 - discount) * (1 + vatRate); }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public double getVatRate() { return vatRate; }
    public double getDiscount() { return discount; }
    public Recipe getRecipe() { return recipe; }
    public void setName(String name) { this.name = name; }
    public void setPrice(double price) { this.price = price; }
    public void setVatRate(double vatRate) { this.vatRate = vatRate; }
    public void setDiscount(double discount) { this.discount = discount; }
    public void setRecipe(Recipe recipe) { this.recipe = recipe; }
}
