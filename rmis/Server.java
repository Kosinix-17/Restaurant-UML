package rmis;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Server extends Employee {
    private final List<Order> orders = new ArrayList<>(); // 1 -> 0..*
    private int nextOrderId = 1;

    public Server(int id, String name, String login, String passwordHash) {
        super(id, name, login, passwordHash);
    }

    public void openTable(Table table) { table.setStatus(TableStatus.OCCUPIED); }

    public Order takeOrder(Table table) {
        if (table.getStatus() != TableStatus.OCCUPIED) openTable(table);
        Order order = new Order(nextOrderId++, LocalDateTime.now(), this, table);
        orders.add(order);
        table.addOrder(order);
        return order;
    }

    public void sendToKitchen(Order order) {
        order.setStatus(OrderStatus.SENT_TO_KITCHEN);
        for (OrderLine l : order.getLines()) l.setStatus(LineStatus.SENT);
    }

    public List<Order> getOrders() { return orders; }
}
