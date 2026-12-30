package pfsm;

public class TransactionDraftStack {
    private final TransactionDraft[] stack =
            new TransactionDraft[100];
    private int top = -1;

    public void push(TransactionDraft draft) {
        if (top == stack.length - 1) {
            System.out.println("Draft stack is full.");
            return;
        }

        stack[++top] = draft;
        System.out.println("Draft saved.");
    }

    public TransactionDraft pop() {
        if (isEmpty()) {
            System.out.println("No draft available.");
            return null;
        }

        TransactionDraft draft = stack[top];
        stack[top--] = null;
        return draft;
    }

    public boolean isEmpty() {
        return top == -1;
    }
}