package rmis;

public class Payment {
    private double amount;
    private double tip;
    private PaymentMethod method;
    private final Bill bill; // 1

    public Payment(double amount, double tip, PaymentMethod method, Bill bill) {
        this.amount = amount;
        this.tip = tip;
        this.method = method;
        this.bill = bill;
    }

    public double getAmount() { return amount; }
    public double getTip() { return tip; }
    public PaymentMethod getMethod() { return method; }
    public Bill getBill() { return bill; }
}
