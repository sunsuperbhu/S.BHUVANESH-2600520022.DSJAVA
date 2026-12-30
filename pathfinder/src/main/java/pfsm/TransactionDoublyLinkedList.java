package pfsm;

public class TransactionDoublyLinkedList {
    private Node head;
    private Node current;

    private static class Node {
        Transaction transaction;
        Node previous;
        Node next;

        Node(Transaction transaction) {
            this.transaction = transaction;
        }
    }

    public void add(Transaction transaction) {
        Node newNode = new Node(transaction);

        if (head == null) {
            head = newNode;
            current = head;
            return;
        }

        Node last = head;
        while (last.next != null) {
            last = last.next;
        }

        last.next = newNode;
        newNode.previous = last;
    }

    public Transaction next() {
        if (current == null) return null;

        Transaction transaction = current.transaction;
        if (current.next != null) current = current.next;
        return transaction;
    }

    public Transaction previous() {
        if (current == null) return null;

        if (current.previous != null) current = current.previous;
        return current.transaction;
    }
}