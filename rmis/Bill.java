package rmis;

import java.util.ArrayList;
import java.util.List;

public class Bill {
    private int id;
    private double total;
    private final Order order;                                   // 1
    private final List<Payment> payments = new ArrayList<>();   // composition 1..*

    public Bill(int id, double total, Order order) {
        this.id = id;
        this.total = total;
        this.order = order;
    }

    /** Divise l'addition en n parts égales. */
    public List<Bill> split(int n) {
        if (n <= 0) throw new IllegalArgumentException("n doit être > 0");
        List<Bill> parts = new ArrayList<>();
        for (int i = 1; i <= n; i++) parts.add(new Bill(id * 100 + i, total / n, order));
        return parts;
    }

    public Payment pay(double amount, double tip, PaymentMethod method) {
        Payment p = new Payment(amount, tip, method, this);
        payments.add(p);
        if (getPaidAmount() >= total) order.setStatus(OrderStatus.PAID);
        return p;
    }

    public double getPaidAmount() { return payments.stream().mapToDouble(Payment::getAmount).sum(); }

    public int getId() { return id; }
    public double getTotal() { return total; }
    public Order getOrder() { return order; }
    public List<Payment> getPayments() { return payments; }
}
