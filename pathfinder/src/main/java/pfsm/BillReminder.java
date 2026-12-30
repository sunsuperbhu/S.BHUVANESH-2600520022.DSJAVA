package pfsm;

public class BillReminder {
    private final String description;
    private final String dueDate;

    public BillReminder(String description, String dueDate) {
        this.description = description;
        this.dueDate = dueDate;
    }

    @Override
    public String toString() {
        return dueDate + " | " + description;
    }
}
