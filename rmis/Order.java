package rmis;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private int id;
    private LocalDateTime date;
    private OrderStatus status = OrderStatus.OPEN;
    private final Server server;                                   // 1
    private final Table table;                                     // 1
    private final List<OrderLine> lines = new ArrayList<>();       // composition 1..*
    private Bill bill;                                             // 1 <-> 1

    public Order(int id, LocalDateTime date, Server server, Table table) {
        this.id = id;
        this.date = date;
        this.server = server;
        this.table = table;
    }

    public OrderLine addLine(Dish dish, int qty) {
        OrderLine line = new OrderLine(dish, qty);
        lines.add(line);
        return line;
    }

    public void removeLine(OrderLine line) { lines.remove(line); }

    public double getTotal() {
        return lines.stream()
                .filter(l -> l.getStatus() != LineStatus.CANCELLED)
                .mapToDouble(OrderLine::getSubtotal)
                .sum();
    }

    public void cancel() {
        status = OrderStatus.CANCELLED;
        lines.forEach(l -> l.setStatus(LineStatus.CANCELLED));
    }

    /** Génère la facture à partir de la commande. */
    public Bill generateBill(int billId) {
        this.bill = new Bill(billId, getTotal(), this);
        return bill;
    }

    public int getId() { return id; }
    public LocalDateTime getDate() { return date; }
    public OrderStatus getStatus() { return status; }
    public Server getServer() { return server; }
    public Table getTable() { return table; }
    public List<OrderLine> getLines() { return lines; }
    public Bill getBill() { return bill; }
    public void setStatus(OrderStatus status) { this.status = status; }
}
