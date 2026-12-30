package pfsm;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    private static final int ARRAY_CAPACITY = 100;
    private static final Transaction[] transactionArray =
            new Transaction[ARRAY_CAPACITY];
    private static final ArrayList<Transaction> transactions =
            new ArrayList<>();
    private static final ArrayList<Subscription> subscriptions =
            new ArrayList<>();
    private static final TransactionSinglyLinkedList history =
            new TransactionSinglyLinkedList();
    private static final TransactionDraftStack draftStack =
            new TransactionDraftStack();
    private static final DraftActionLinkedStack draftActions =
            new DraftActionLinkedStack();
    private static final BillReminderQueue billReminders =
            new BillReminderQueue();
    private static final RecurringReminderQueue recurringReminders =
            new RecurringReminderQueue();
    private static final Scanner scanner = new Scanner(System.in);
    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd-MM-uuuu")
                    .withResolverStyle(ResolverStyle.STRICT);

    private static int arrayCount;
    private static int nextTransactionId = 1;
    private static int nextSubscriptionId = 1;

    public static void main(String[] args) {
        while (true) {
            displayMenu();
            Integer choice = readInteger("Enter choice: ");
            if (choice == null || choice == 0) {
                System.out.println("Thank you.");
                return;
            }

            switch (choice) {
                case 1 -> transactionsMenu();
                case 2 -> subscriptionsMenu();
                case 3 -> linkedListsMenu();
                case 4 -> draftsMenu();
                case 5 -> billRemindersMenu();
                case 6 -> recurringRemindersMenu();
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void displayMenu() {
        System.out.println("\n===== Personal Finance and Subscription Management =====");
        System.out.println("1. Transactions");
        System.out.println("2. Subscriptions");
        System.out.println("3. Linked lists and data structure comparison");
        System.out.println("4. Draft and linked-stack operations");
        System.out.println("5. Bill reminder FIFO queue");
        System.out.println("6. Recurring reminder circular queue and subscription display");
        System.out.println("0. Exit");
    }

    private static void transactionsMenu() {
        while (true) {
            System.out.println("\n--- Transactions ---");
            System.out.println("1. Add to transaction array");
            System.out.println("2. Display transaction array");
            System.out.println("3. Update transaction array record");
            System.out.println("4. Delete transaction array record");
            System.out.println("5. Add to transaction ArrayList");
            System.out.println("6. Search transaction ArrayList");
            System.out.println("7. Display transaction ArrayList");
            System.out.println("8. Update transaction ArrayList record");
            System.out.println("9. Remove transaction ArrayList record");
            System.out.println("0. Back");
            Integer choice = readInteger("Enter choice: ");
            if (choice == null || choice == 0) return;

            switch (choice) {
                case 1 -> addArrayTransaction();
                case 2 -> displayArrayTransactions();
                case 3 -> updateArrayTransaction();
                case 4 -> deleteArrayTransaction();
                case 5 -> addTransaction();
                case 6 -> searchTransactions();
                case 7 -> displayTransactions();
                case 8 -> updateTransaction();
                case 9 -> removeTransaction();
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void subscriptionsMenu() {
        while (true) {
            System.out.println("\n--- Subscriptions ---");
            System.out.println("1. Add subscription");
            System.out.println("2. Search subscriptions");
            System.out.println("3. Display subscriptions");
            System.out.println("4. Update subscription");
            System.out.println("5. Remove subscription");
            System.out.println("6. Toggle subscription status");
            System.out.println("0. Back");
            Integer choice = readInteger("Enter choice: ");
            if (choice == null || choice == 0) return;

            switch (choice) {
                case 1 -> addSubscription();
                case 2 -> searchSubscriptions();
                case 3 -> displaySubscriptions();
                case 4 -> updateSubscription();
                case 5 -> removeSubscription();
                case 6 -> toggleSubscriptionStatus();
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void linkedListsMenu() {
        while (true) {
            System.out.println("\n--- Linked Lists and Comparison ---");
            System.out.println("1. View singly linked transaction history");
            System.out.println("2. Navigate with doubly linked list");
            System.out.println("3. Compare array, ArrayList, and linked list");
            System.out.println("0. Back");
            Integer choice = readInteger("Enter choice: ");
            if (choice == null || choice == 0) return;

            switch (choice) {
                case 1 -> history.display();
                case 2 -> navigateTransactions();
                case 3 -> compareDataStructures();
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void draftsMenu() {
        while (true) {
            System.out.println("\n--- Drafts ---");
            System.out.println("1. Add draft");
            System.out.println("2. Undo draft entry");
            System.out.println("3. Post draft");
            System.out.println("4. View recent draft actions");
            System.out.println("5. Remove recent draft action from linked stack");
            System.out.println("0. Back");
            Integer choice = readInteger("Enter choice: ");
            if (choice == null || choice == 0) return;

            switch (choice) {
                case 1 -> addDraft();
                case 2 -> undoDraft();
                case 3 -> postDraft();
                case 4 -> draftActions.display();
                case 5 -> popRecentDraftAction();
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void billRemindersMenu() {
        while (true) {
            System.out.println("\n--- Bill Reminders (FIFO Queue) ---");
            System.out.println("1. Add bill reminder");
            System.out.println("2. View bill reminders");
            System.out.println("3. Process next bill reminder");
            System.out.println("0. Back");
            Integer choice = readInteger("Enter choice: ");
            if (choice == null || choice == 0) return;

            switch (choice) {
                case 1 -> addBillReminder();
                case 2 -> billReminders.display();
                case 3 -> processBillReminder();
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void recurringRemindersMenu() {
        while (true) {
            System.out.println("\n--- Recurring Reminders ---");
            System.out.println("1. Schedule recurring reminder");
            System.out.println("2. View circular reminder queue");
            System.out.println("3. Process and reschedule next reminder");
            System.out.println("4. Display recurring subscriptions (iterative)");
            System.out.println("5. Display recurring subscriptions (recursive)");
            System.out.println("0. Back");
            Integer choice = readInteger("Enter choice: ");
            if (choice == null || choice == 0) return;

            switch (choice) {
                case 1 -> scheduleRecurringReminder();
                case 2 -> recurringReminders.display();
                case 3 -> processRecurringReminder();
                case 4 -> displayRecurringSubscriptionsIteratively();
                case 5 -> displayRecurringSubscriptionsRecursively();
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void addArrayTransaction() {
        if (arrayCount == transactionArray.length) {
            System.out.println("Transaction array is full.");
            return;
        }

        String date = readDate("Date (DD-MM-YYYY): ");
        Double amount = readAmount("Amount: ");
        if (date == null || amount == null) return;

        transactionArray[arrayCount++] =
                new Transaction(nextTransactionId++, date, amount);
        System.out.println("Transaction added to array.");
    }

    private static void displayArrayTransactions() {
        if (arrayCount == 0) {
            System.out.println("No transactions in the array.");
            return;
        }

        for (int i = 0; i < arrayCount; i++) {
            System.out.println(transactionArray[i]);
        }
    }

    private static void updateArrayTransaction() {
        displayArrayTransactions();
        if (arrayCount == 0) return;

        Integer id = readInteger("Enter transaction ID to update: ");
        if (id == null) return;
        int index = findArrayTransaction(id);
        if (index == -1) {
            System.out.println("Transaction not found in array.");
            return;
        }

        String date = readDate("New date (DD-MM-YYYY): ");
        Double amount = readAmount("New amount: ");
        if (date == null || amount == null) return;

        transactionArray[index].setDate(date);
        transactionArray[index].setAmount(amount);
        System.out.println("Array transaction updated.");
    }

    private static void deleteArrayTransaction() {
        displayArrayTransactions();
        if (arrayCount == 0) return;

        Integer id = readInteger("Enter transaction ID to delete: ");
        if (id == null) return;
        int index = findArrayTransaction(id);
        if (index == -1) {
            System.out.println("Transaction not found in array.");
            return;
        }

        for (int i = index; i < arrayCount - 1; i++) {
            transactionArray[i] = transactionArray[i + 1];
        }
        transactionArray[--arrayCount] = null;
        System.out.println("Array transaction deleted.");
    }

    private static int findArrayTransaction(int id) {
        for (int i = 0; i < arrayCount; i++) {
            if (transactionArray[i].getId() == id) return i;
        }
        return -1;
    }

    private static void addTransaction() {
        String date = readDate("Date (DD-MM-YYYY): ");
        Double amount = readAmount("Amount: ");
        if (date == null || amount == null) return;

        Transaction transaction =
                new Transaction(nextTransactionId++, date, amount);
        transactions.add(transaction);
        history.add(transaction);
        System.out.println("Transaction added to ArrayList.");
    }

    private static void searchTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }

        Integer id = readInteger("Enter transaction ID to search: ");
        if (id == null) return;
        Transaction transaction = findTransaction(id);
        if (transaction == null) {
            System.out.println("Transaction not found.");
        } else {
            System.out.println(transaction);
        }
    }

    private static void displayTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }

        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
    }

    private static void removeTransaction() {
        displayTransactions();
        if (transactions.isEmpty()) return;

        Integer id = readInteger("Enter transaction ID to remove: ");
        if (id == null) return;
        Transaction transaction = findTransaction(id);
        if (transaction == null) {
            System.out.println("Transaction not found.");
            return;
        }

        transactions.remove(transaction);
        history.remove(id);
        System.out.println("Transaction removed.");
    }

    private static void updateTransaction() {
        displayTransactions();
        if (transactions.isEmpty()) return;

        Integer id = readInteger("Enter transaction ID to update: ");
        if (id == null) return;
        Transaction transaction = findTransaction(id);
        if (transaction == null) {
            System.out.println("Transaction not found.");
            return;
        }

        String date = readDate("New date (DD-MM-YYYY): ");
        Double amount = readAmount("New amount: ");
        if (date == null || amount == null) return;
        transaction.setDate(date);
        transaction.setAmount(amount);
        System.out.println("Transaction updated.");
    }

    private static Transaction findTransaction(int id) {
        for (Transaction transaction : transactions) {
            if (transaction.getId() == id) return transaction;
        }
        return null;
    }

    private static void addSubscription() {
        String name = readText("Subscription name: ");
        Double amount = readAmount("Amount: ");
        String billingDate = readDate("Billing date (DD-MM-YYYY): ");
        Boolean recurring = readYesNo("Recurring subscription? (Y/N): ");
        if (name == null || amount == null || billingDate == null
                || recurring == null) {
            return;
        }

        subscriptions.add(new Subscription(
                nextSubscriptionId++, name, amount, billingDate, recurring));
        System.out.println("Subscription added.");
    }

    private static void searchSubscriptions() {
        if (subscriptions.isEmpty()) {
            System.out.println("No subscriptions available.");
            return;
        }

        String query = readText("Enter subscription name to search: ");
        if (query == null) return;
        String searchText = query.toLowerCase(Locale.ROOT);
        boolean found = false;

        for (Subscription subscription : subscriptions) {
            if (subscription.getName().toLowerCase(Locale.ROOT)
                    .contains(searchText)) {
                System.out.println(subscription);
                found = true;
            }
        }
        if (!found) System.out.println("Subscription not found.");
    }

    private static void displaySubscriptions() {
        if (subscriptions.isEmpty()) {
            System.out.println("No subscriptions available.");
            return;
        }

        for (Subscription subscription : subscriptions) {
            System.out.println(subscription);
        }
    }

    private static void removeSubscription() {
        displaySubscriptions();
        if (subscriptions.isEmpty()) return;

        Integer id = readInteger("Enter subscription ID to remove: ");
        if (id == null) return;
        int index = findSubscription(id);
        if (index == -1) {
            System.out.println("Subscription not found.");
            return;
        }

        subscriptions.remove(index);
        System.out.println("Subscription removed.");
    }

    private static void updateSubscription() {
        displaySubscriptions();
        if (subscriptions.isEmpty()) return;

        Integer id = readInteger("Enter subscription ID to update: ");
        if (id == null) return;
        int index = findSubscription(id);
        if (index == -1) {
            System.out.println("Subscription not found.");
            return;
        }

        String name = readText("New subscription name: ");
        Double amount = readAmount("New amount: ");
        String billingDate = readDate("New billing date (DD-MM-YYYY): ");
        Boolean recurring = readYesNo("Recurring subscription? (Y/N): ");
        if (name == null || amount == null || billingDate == null
                || recurring == null) {
            return;
        }

        Subscription subscription = subscriptions.get(index);
        subscription.setName(name);
        subscription.setAmount(amount);
        subscription.setBillingDate(billingDate);
        subscription.setRecurring(recurring);
        System.out.println("Subscription updated.");
    }

    private static void toggleSubscriptionStatus() {
        displaySubscriptions();
        if (subscriptions.isEmpty()) return;

        Integer id = readInteger("Enter subscription ID to toggle: ");
        if (id == null) return;
        int index = findSubscription(id);
        if (index == -1) {
            System.out.println("Subscription not found.");
            return;
        }

        Subscription subscription = subscriptions.get(index);
        subscription.setActive(!subscription.isActive());
        System.out.println("Subscription is now "
                + (subscription.isActive() ? "active." : "inactive."));
    }

    private static int findSubscription(int id) {
        for (int i = 0; i < subscriptions.size(); i++) {
            if (subscriptions.get(i).getId() == id) return i;
        }
        return -1;
    }

    private static Subscription findSubscriptionRecord(int id) {
        int index = findSubscription(id);
        return index == -1 ? null : subscriptions.get(index);
    }

    private static void navigateTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }

        TransactionDoublyLinkedList linkedList =
                new TransactionDoublyLinkedList();
        for (Transaction transaction : transactions) {
            linkedList.add(transaction);
        }

        while (true) {
            System.out.println("N - Next");
            System.out.println("P - Previous");
            System.out.println("E - Exit navigation");
            String option = readText("Enter option: ");
            if (option == null) return;

            switch (option.toUpperCase(Locale.ROOT)) {
                case "N" -> printNavigationResult(linkedList.next());
                case "P" -> printNavigationResult(linkedList.previous());
                case "E" -> { return; }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void printNavigationResult(Transaction transaction) {
        if (transaction == null) {
            System.out.println("No transactions available.");
        } else {
            System.out.println(transaction);
        }
    }

    private static void compareDataStructures() {
        Transaction[] samples = {
                new Transaction(1, "01-01-2026", 100.0),
                new Transaction(2, "02-01-2026", 200.0),
                new Transaction(3, "03-01-2026", 300.0)
        };
        ArrayList<Transaction> arrayListSamples = new ArrayList<>();
        TransactionSinglyLinkedList linkedSamples =
                new TransactionSinglyLinkedList();
        for (Transaction sample : samples) {
            arrayListSamples.add(sample);
            linkedSamples.add(sample);
        }

        System.out.println("The same sample transactions in each structure:");
        System.out.println("Array:");
        for (Transaction sample : samples) {
            System.out.println(sample);
        }
        System.out.println("ArrayList:");
        for (Transaction sample : arrayListSamples) {
            System.out.println(sample);
        }
        System.out.println("Linked list:");
        linkedSamples.display();
        System.out.println("Array: fixed size and direct indexed access.");
        System.out.println("ArrayList: resizable and supports indexed access.");
        System.out.println("Linked list: grows by nodes and is traversed in order.");
    }

    private static void addDraft() {
        String date = readDate("Draft date (DD-MM-YYYY): ");
        Double amount = readAmount("Draft amount: ");
        if (date == null || amount == null) return;

        draftStack.push(new TransactionDraft(date, amount));
        draftActions.push("Draft entered: " + date + " | Rs. " + amount);
    }

    private static void undoDraft() {
        TransactionDraft draft = draftStack.pop();
        if (draft != null) {
            draftActions.push("Draft undone: "
                    + draft.getDate() + " | Rs. " + draft.getAmount());
            System.out.println("Draft undone: " + draft.getDate()
                    + " | Rs. " + draft.getAmount());
        }
    }

    private static void postDraft() {
        TransactionDraft draft = draftStack.pop();
        if (draft == null) return;

        Transaction transaction = new Transaction(
                nextTransactionId++, draft.getDate(), draft.getAmount());
        transactions.add(transaction);
        history.add(transaction);
        draftActions.push("Draft posted as transaction "
                + transaction.getId() + " (posted transaction cannot be undone).");
        System.out.println("Draft posted to ArrayList as transaction "
                + transaction.getId() + ".");
    }

    private static void popRecentDraftAction() {
        String action = draftActions.pop();
        if (action == null) {
            System.out.println("No recent draft actions.");
        } else {
            System.out.println("Removed draft-action log: " + action);
            System.out.println("This does not undo or remove any posted transaction.");
        }
    }

    private static void addBillReminder() {
        String description = readText("Bill reminder description: ");
        String date = readDate("Due date (DD-MM-YYYY): ");
        if (description == null || date == null) return;
        if (!billReminders.enqueue(new BillReminder(description, date))) {
            System.out.println("Bill reminder queue is full.");
            return;
        }
        System.out.println("Bill reminder added to FIFO queue.");
    }

    private static void processBillReminder() {
        BillReminder reminder = billReminders.dequeue();
        if (reminder == null) {
            System.out.println("No bill reminders in the queue.");
        } else {
            System.out.println("Bill reminder processed: " + reminder);
        }
    }

    private static void scheduleRecurringReminder() {
        displaySubscriptions();
        if (subscriptions.isEmpty()) return;

        Integer id = readInteger("Enter recurring subscription ID: ");
        if (id == null) return;
        Subscription subscription = findSubscriptionRecord(id);
        if (subscription == null || !subscription.isRecurring()
                || !subscription.isActive()) {
            System.out.println("Recurring subscription not found.");
            return;
        }

        LocalDate billingDate = LocalDate.parse(
                subscription.getBillingDate(), DATE_FORMAT);
        LocalDate nextDate = nextMonthlyDate(
                billingDate.getDayOfMonth(), LocalDate.now());
        RecurringReminder reminder = new RecurringReminder(
                subscription, billingDate.getDayOfMonth(), nextDate);
        if (!recurringReminders.enqueue(reminder)) {
            System.out.println("Recurring reminder queue is full.");
            return;
        }
        System.out.println("Recurring reminder scheduled.");
    }

    private static LocalDate nextMonthlyDate(int billingDay, LocalDate today) {
        YearMonth currentMonth = YearMonth.from(today);
        LocalDate nextDate = dateForBillingDay(currentMonth, billingDay);
        if (nextDate.isBefore(today)) {
            nextDate = dateForBillingDay(currentMonth.plusMonths(1), billingDay);
        }
        return nextDate;
    }

    private static LocalDate dateForBillingDay(
            YearMonth month, int billingDay) {
        return month.atDay(Math.min(billingDay, month.lengthOfMonth()));
    }

    private static void processRecurringReminder() {
        RecurringReminder reminder = recurringReminders.dequeue();
        if (reminder == null) {
            System.out.println("No recurring reminders scheduled.");
            return;
        }

        System.out.println("Recurring reminder processed: " + reminder);
        reminder.advanceOneMonth();
        if (!recurringReminders.enqueue(reminder)) {
            System.out.println("Could not reschedule recurring reminder: "
                    + "queue is full.");
            return;
        }
        System.out.println("Next occurrence rescheduled: " + reminder);
    }

    private static void displayRecurringSubscriptionsIteratively() {
        boolean found = false;
        System.out.println("Recurring subscriptions (iterative):");
        for (Subscription subscription : subscriptions) {
            if (subscription.isRecurring() && subscription.isActive()) {
                System.out.println(subscription);
                found = true;
            }
        }
        if (!found) System.out.println("No recurring subscriptions.");
    }

    private static void displayRecurringSubscriptionsRecursively() {
        System.out.println("Recurring subscriptions (recursive):");
        if (!displayRecurringSubscriptionsRecursively(0)) {
            System.out.println("No recurring subscriptions.");
        }
    }

    private static boolean displayRecurringSubscriptionsRecursively(int index) {
        if (index >= subscriptions.size()) return false;
        Subscription subscription = subscriptions.get(index);
        boolean found = subscription.isRecurring() && subscription.isActive();
        if (found) System.out.println(subscription);
        return displayRecurringSubscriptionsRecursively(index + 1) || found;
    }

    private static Integer readInteger(String prompt) {
        while (true) {
            String value = readText(prompt);
            if (value == null) return null;
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static Double readAmount(String prompt) {
        while (true) {
            String value = readText(prompt);
            if (value == null) return null;
            try {
                double amount = Double.parseDouble(value);
                if (Double.isFinite(amount) && amount > 0) return amount;
            } catch (NumberFormatException exception) {
                // Show one message for malformed and non-positive values.
            }
            System.out.println("Enter a positive amount.");
        }
    }

    private static String readDate(String prompt) {
        while (true) {
            String value = readText(prompt);
            if (value == null) return null;
            try {
                LocalDate.parse(value, DATE_FORMAT);
                return value;
            } catch (DateTimeParseException exception) {
                System.out.println("Enter a valid date in DD-MM-YYYY format.");
            }
        }
    }

    private static Boolean readYesNo(String prompt) {
        while (true) {
            String value = readText(prompt);
            if (value == null) return null;
            if (value.equalsIgnoreCase("Y")) return true;
            if (value.equalsIgnoreCase("N")) return false;
            System.out.println("Enter Y or N.");
        }
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) return null;
        String value = scanner.nextLine().trim();
        while (value.isEmpty()) {
            System.out.println("A value is required.");
            System.out.print(prompt);
            if (!scanner.hasNextLine()) return null;
            value = scanner.nextLine().trim();
        }
        return value;
    }
}
