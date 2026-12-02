package rmis;

import java.time.LocalDateTime;

public class Delivery {
    private LocalDateTime date;
    private DeliveryStatus status;

    public Delivery(LocalDateTime date) {
        this.date = date;
        this.status = DeliveryStatus.PENDING;
    }

    public LocalDateTime getDate() { return date; }
    public DeliveryStatus getStatus() { return status; }
    public void setDate(LocalDateTime date) { this.date = date; }
    public void setStatus(DeliveryStatus status) { this.status = status; }
}
