package rmis;

import java.util.ArrayList;
import java.util.List;

public class Table {
    private int number;
    private int seats;
    private TableStatus status = TableStatus.FREE;
    private final List<Order> orders = new ArrayList<>(); // 1 -> 0..*

    public Table(int number, int seats) {
        this.number = number;
        this.seats = seats;
    }

    public void addOrder(Order o) { orders.add(o); }

    public int getNumber() { return number; }
    public int getSeats() { return seats; }
    public TableStatus getStatus() { return status; }
    public void setStatus(TableStatus status) { this.status = status; }
    public List<Order> getOrders() { return orders; }
}
