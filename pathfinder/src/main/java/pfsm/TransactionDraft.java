package pfsm;

public class TransactionDraft {
    private String date;
    private double amount;

    public TransactionDraft(String date, double amount) {
        this.date = date;
        this.amount = amount;
    }

    public String getDate() { return date; }
    public double getAmount() { return amount; }
}