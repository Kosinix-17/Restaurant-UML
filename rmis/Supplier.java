package rmis;

import java.util.ArrayList;
import java.util.List;

public class Supplier {
    private String name;
    private String contact;
    private final List<PurchaseOrder> purchaseOrders = new ArrayList<>(); // 1 -> 0..*

    public Supplier(String name, String contact) {
        this.name = name;
        this.contact = contact;
    }

    public void confirmDelivery(Delivery delivery) { delivery.setStatus(DeliveryStatus.DELIVERED); }

    public String getName() { return name; }
    public String getContact() { return contact; }
    public void setName(String name) { this.name = name; }
    public void setContact(String contact) { this.contact = contact; }
    public List<PurchaseOrder> getPurchaseOrders() { return purchaseOrders; }
}
