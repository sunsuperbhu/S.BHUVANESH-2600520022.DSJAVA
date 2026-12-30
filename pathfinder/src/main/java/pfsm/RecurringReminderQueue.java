package pfsm;

public class RecurringReminderQueue {
    private static final int CAPACITY = 100;
    private final RecurringReminder[] reminders =
            new RecurringReminder[CAPACITY];
    private int front;
    private int size;

    public boolean enqueue(RecurringReminder reminder) {
        if (size == CAPACITY) return false;
        int rear = (front + size) % CAPACITY;
        reminders[rear] = reminder;
        size++;
        return true;
    }

    public RecurringReminder dequeue() {
        if (size == 0) return null;
        RecurringReminder reminder = reminders[front];
        reminders[front] = null;
        front = (front + 1) % CAPACITY;
        size--;
        return reminder;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("No recurring reminders scheduled.");
            return;
        }

        System.out.println("Recurring reminders in circular queue order:");
        for (int i = 0; i < size; i++) {
            System.out.println(reminders[(front + i) % CAPACITY]);
        }
    }
}
