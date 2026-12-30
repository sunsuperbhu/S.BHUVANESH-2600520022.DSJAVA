package pfsm;

public class DraftActionLinkedStack {
    private static class Node {
        private final String action;
        private Node next;

        private Node(String action, Node next) {
            this.action = action;
            this.next = next;
        }
    }

    private Node top;

    public void push(String action) {
        top = new Node(action, top);
    }

    public String pop() {
        if (top == null) return null;
        String action = top.action;
        top = top.next;
        return action;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("No recent draft actions.");
            return;
        }

        System.out.println("Recent draft actions (most recent first):");
        Node current = top;
        while (current != null) {
            System.out.println(current.action);
            current = current.next;
        }
    }
}
