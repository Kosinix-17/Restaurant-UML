package rmis;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class KitchenAssistant extends Employee {
    private final List<PrepTask> tasks = new ArrayList<>(); // 1 -> 0..*
    private final List<Waste> wastes = new ArrayList<>();   // 1 -> 0..*

    public KitchenAssistant(int id, String name, String login, String passwordHash) {
        super(id, name, login, passwordHash);
    }

    public Waste declareWaste(Ingredient ingredient, double qty) {
        Waste w = new Waste(qty, LocalDateTime.now(), "Déclaré par " + getName(), ingredient, this);
        wastes.add(w);
        ingredient.getStockItem().deduct(qty);
        return w;
    }

    /** Marque la ligne comme préparée et déduit les ingrédients du stock (include « Deduct stock »). */
    public void markDishPrepared(OrderLine orderLine) {
        orderLine.setStatus(LineStatus.PREPARED);
        Recipe recipe = orderLine.getDish().getRecipe();
        if (recipe != null) {
            for (RecipeIngredient ri : recipe.getIngredients()) {
                ri.getIngredient().getStockItem().deduct(ri.getQuantityNeeded() * orderLine.getQuantity());
            }
        }
    }

    public void addTask(PrepTask t) { tasks.add(t); }
    public List<PrepTask> getTasks() { return tasks; }
    public List<Waste> getWastes() { return wastes; }
}
