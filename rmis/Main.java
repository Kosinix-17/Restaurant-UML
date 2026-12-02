package rmis;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        // Personnel
        Manager manager = new Manager(1, "Alice", "alice", "hash1");
        HeadChef chef = new HeadChef(2, "Bob", "bob", "hash2");
        KitchenAssistant commis = new KitchenAssistant(3, "Clara", "clara", "hash3");
        Server server = new Server(4, "David", "david", "hash4");

        // Stock + recette + plat
        Ingredient tomate = new Ingredient("Tomate", "kg", 10, 2);
        Ingredient pates = new Ingredient("Pâtes", "kg", 5, 1);
        chef.registerStockItem(tomate.getStockItem());
        chef.registerStockItem(pates.getStockItem());

        Recipe recipe = new Recipe("Cuire les pâtes, ajouter la sauce tomate.");
        recipe.addIngredient(tomate, 0.2);
        recipe.addIngredient(pates, 0.15);
        Dish pastaDish = new Dish("Pâtes tomate", 12.0, 0.10, 0.0, recipe);

        // Scénario A : prise de commande
        Table table = new Table(5, 4);
        Order order = server.takeOrder(table);
        OrderLine line = order.addLine(pastaDish, 2);
        server.sendToKitchen(order);

        // Cuisine
        chef.assignPrepTask(pastaDish, commis);
        commis.markDishPrepared(line);
        System.out.printf("Stock tomate : %.2f kg%n", tomate.getStockItem().getQuantity());

        // Scénario B : paiement
        Bill bill = order.generateBill(1);
        Payment payment = bill.pay(bill.getTotal(), 3.0, PaymentMethod.CARD);
        manager.addPayment(payment);
        manager.validateTipDistribution();

        System.out.printf("Total addition : %.2f €%n", bill.getTotal());
        System.out.println("Statut commande : " + order.getStatus());

        // Réapprovisionnement
        Supplier supplier = new Supplier("Primeur SA", "contact@primeur.fr");
        PurchaseOrder po = chef.createPurchaseOrder(supplier);
        po.addLine(tomate, 5);
        Delivery delivery = new Delivery(LocalDateTime.now());
        chef.receiveDelivery(po, delivery);
        System.out.printf("Stock tomate après livraison : %.2f kg%n", tomate.getStockItem().getQuantity());
    }
}
