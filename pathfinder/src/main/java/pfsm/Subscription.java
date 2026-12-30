package pfsm;

public class Subscription {
    private int id;
    private String name;
    private double amount;
    private String billingDate;
    private boolean recurring;
    private boolean active = true;

    public Subscription(int id, String name, double amount,
                        String billingDate, boolean recurring) {
        this.id = id;
        this.name = name;
        this.amount = amount;
        this.billingDate = billingDate;
        this.recurring = recurring;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getAmount() { return amount; }
    public String getBillingDate() { return billingDate; }
    public void setName(String name) { this.name = name; }
    public void setAmount(double amount) { this.amount = amount; }
    public void setBillingDate(String billingDate) {
        this.billingDate = billingDate;
    }
    public boolean isRecurring() { return recurring; }
    public void setRecurring(boolean recurring) { this.recurring = recurring; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    @Override
    public String toString() {
        return id + " | " + name + " | Rs. " + amount
                + " | Billing date: " + billingDate
                + " | " + (recurring ? "Recurring" : "One-time")
                + " | " + (active ? "Active" : "Inactive");
    }
}