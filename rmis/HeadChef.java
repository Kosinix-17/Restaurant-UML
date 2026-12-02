package rmis;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class HeadChef extends Employee {
    private final List<PurchaseOrder> purchaseOrders = new ArrayList<>(); // 1 -> 0..*
    private final List<PrepTask> prepTasks = new ArrayList<>();           // 1 -> 0..*
    private final List<Recipe> recipes = new ArrayList<>();
    private final List<StockItem> stock = new ArrayList<>();

    public HeadChef(int id, String name, String login, String passwordHash) {
        super(id, name, login, passwordHash);
    }

    public PurchaseOrder createPurchaseOrder(Supplier supplier) {
        PurchaseOrder po = new PurchaseOrder(purchaseOrders.size() + 1, LocalDateTime.now(), supplier, this);
        purchaseOrders.add(po);
        return po;
    }

    public PrepTask assignPrepTask(Dish dish, KitchenAssistant assistant) {
        PrepTask task = new PrepTask("Préparer " + dish.getName(), LocalDateTime.now().plusMinutes(20), this, assistant, dish);
        prepTasks.add(task);
        assistant.addTask(task);
        return task;
    }

    public void manageRecipes() { System.out.println(recipes.size() + " recette(s) gérée(s)."); }
    public void addRecipe(Recipe r) { recipes.add(r); }

    public void receiveDelivery(PurchaseOrder po, Delivery delivery) {
        po.addDelivery(delivery);
        delivery.setStatus(DeliveryStatus.DELIVERED);
        po.setStatus(POStatus.RECEIVED);
        for (PurchaseOrderLine line : po.getLines()) {
            line.getIngredient().getStockItem().add(line.getQuantity());
        }
    }

    public List<StockItem> checkStockLevels() {
        List<StockItem> low = new ArrayList<>();
        for (StockItem s : stock) if (s.isLow()) low.add(s);
        return low;
    }

    public void registerStockItem(StockItem s) { stock.add(s); }
    public List<PurchaseOrder> getPurchaseOrders() { return purchaseOrders; }
    public List<PrepTask> getPrepTasks() { return prepTasks; }
}
