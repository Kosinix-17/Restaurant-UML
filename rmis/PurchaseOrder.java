package rmis;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PurchaseOrder {
    private int id;
    private LocalDateTime date;
    private POStatus status = POStatus.DRAFT;
    private final Supplier supplier;                                     // 1
    private final HeadChef headChef;                                     // 1
    private final List<Delivery> deliveries = new ArrayList<>();         // 0..*
    private final List<PurchaseOrderLine> lines = new ArrayList<>();     // composition 1..*

    public PurchaseOrder(int id, LocalDateTime date, Supplier supplier, HeadChef headChef) {
        this.id = id;
        this.date = date;
        this.supplier = supplier;
        this.headChef = headChef;
        supplier.getPurchaseOrders().add(this);
    }

    public PurchaseOrderLine addLine(Ingredient ingredient, double quantity) {
        PurchaseOrderLine line = new PurchaseOrderLine(quantity, ingredient);
        lines.add(line);
        return line;
    }

    public void addDelivery(Delivery d) { deliveries.add(d); }

    public int getId() { return id; }
    public LocalDateTime getDate() { return date; }
    public POStatus getStatus() { return status; }
    public void setStatus(POStatus status) { this.status = status; }
    public Supplier getSupplier() { return supplier; }
    public HeadChef getHeadChef() { return headChef; }
    public List<Delivery> getDeliveries() { return deliveries; }
    public List<PurchaseOrderLine> getLines() { return lines; }
}
