package pfsm;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class Co2DataStructuresTest {
    @Test
    void billReminderQueuePreservesFifoOrderAfterWrapping() {
        BillReminderQueue queue = new BillReminderQueue();
        for (int i = 0; i < 100; i++) {
            assertTrue(queue.enqueue(new BillReminder("Bill " + i, "Due " + i)));
        }
        for (int i = 0; i < 70; i++) {
            assertEquals("Due " + i + " | Bill " + i,
                    queue.dequeue().toString());
        }
        for (int i = 100; i < 170; i++) {
            assertTrue(queue.enqueue(new BillReminder("Bill " + i, "Due " + i)));
        }
        for (int i = 70; i < 170; i++) {
            assertEquals("Due " + i + " | Bill " + i,
                    queue.dequeue().toString());
        }
        assertNull(queue.dequeue());
    }

    @Test
    void recurringReminderQueueWrapsAndRetainsFifoOrder() {
        RecurringReminderQueue queue = new RecurringReminderQueue();
        for (int i = 0; i < 100; i++) {
            assertTrue(queue.enqueue(reminder(i)));
        }
        for (int i = 0; i < 70; i++) {
            assertTrue(queue.dequeue().toString().contains("Plan " + i));
        }
        for (int i = 100; i < 170; i++) {
            assertTrue(queue.enqueue(reminder(i)));
        }
        for (int i = 70; i < 170; i++) {
            assertTrue(queue.dequeue().toString().contains("Plan " + i));
        }
        assertTrue(queue.isEmpty());
    }

    @Test
    void recurringReminderClampsMonthEndAndMovesToFollowingMonth() {
        RecurringReminder reminder = new RecurringReminder(
                new Subscription(1, "Plan", 10.0, "31-01-2026", true),
                31,
                LocalDate.of(2026, 1, 31));

        reminder.advanceOneMonth();
        assertTrue(reminder.toString().startsWith("28-02-2026"));
        reminder.advanceOneMonth();
        assertTrue(reminder.toString().startsWith("31-03-2026"));
    }

    @Test
    void linkedDraftActionStackIsLastInFirstOut() {
        DraftActionLinkedStack stack = new DraftActionLinkedStack();
        stack.push("Draft added");
        stack.push("Draft undone");

        assertEquals("Draft undone", stack.pop());
        assertEquals("Draft added", stack.pop());
        assertNull(stack.pop());
        assertTrue(stack.isEmpty());
    }

    @Test
    void draftUndoStackStoresDraftsOnly() {
        TransactionDraftStack stack = new TransactionDraftStack();
        TransactionDraft draft = new TransactionDraft("10-12-2026", 20.0);

        stack.push(draft);

        assertEquals(draft, stack.pop());
        assertNull(stack.pop());
    }

    private static RecurringReminder reminder(int id) {
        return new RecurringReminder(
                new Subscription(id, "Plan " + id, 10.0, "01-01-2026", true),
                1,
                LocalDate.of(2026, 1, 1));
    }
}
