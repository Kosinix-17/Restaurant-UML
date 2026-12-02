package rmis;

import java.util.ArrayList;
import java.util.List;

public class Manager extends Employee {
    private final List<Employee> employees = new ArrayList<>();
    private final List<Payment> payments = new ArrayList<>(); // association 1 -> 0..*

    public Manager(int id, String name, String login, String passwordHash) {
        super(id, name, login, passwordHash);
    }

    public void setPrice(Dish dish, double price) { dish.setPrice(price); }

    public void validateTipDistribution() {
        double totalTips = payments.stream().mapToDouble(Payment::getTip).sum();
        System.out.println("Pourboires validés : " + totalTips);
    }

    public void manageEmployees() { System.out.println(employees.size() + " employé(s) géré(s)."); }

    public double viewFinancialReport() {
        return payments.stream().mapToDouble(Payment::getAmount).sum();
    }

    public void analyseWaste() { System.out.println("Analyse du gaspillage..."); }

    public void addEmployee(Employee e) { employees.add(e); }
    public void addPayment(Payment p) { payments.add(p); }
    public List<Employee> getEmployees() { return employees; }
}
