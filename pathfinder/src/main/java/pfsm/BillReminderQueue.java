package pfsm;

public class BillReminderQueue {
    private static final int CAPACITY = 100;
    private final BillReminder[] reminders = new BillReminder[CAPACITY];
    private int front;
    private int size;

    public boolean enqueue(BillReminder reminder) {
        if (size == CAPACITY) return false;
        int rear = (front + size) % CAPACITY;
        reminders[rear] = reminder;
        size++;
        return true;
    }

    public BillReminder dequeue() {
        if (size == 0) return null;
        BillReminder reminder = reminders[front];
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
            System.out.println("No bill reminders in the queue.");
            return;
        }

        System.out.println("Bill reminders in FIFO order:");
        for (int i = 0; i < size; i++) {
            System.out.println(reminders[(front + i) % CAPACITY]);
        }
    }
}
