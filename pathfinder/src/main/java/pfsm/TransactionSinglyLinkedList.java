package pfsm;

public class TransactionSinglyLinkedList {
    private Node head;

    private static class Node {
        Transaction transaction;
        Node next;

        Node(Transaction transaction) {
            this.transaction = transaction;
        }
    }

    public void add(Transaction transaction) {
        Node newNode = new Node(transaction);

        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
    }

    public void display() {
        if (head == null) {
            System.out.println("No transaction history.");
            return;
        }

        Node current = head;
        while (current != null) {
            System.out.println(current.transaction);
            current = current.next;
        }
    }

    public boolean remove(int id) {
        if (head == null) return false;

        if (head.transaction.getId() == id) {
            head = head.next;
            return true;
        }

        Node current = head;
        while (current.next != null) {
            if (current.next.transaction.getId() == id) {
                current.next = current.next.next;
                return true;
            }
            current = current.next;
        }

        return false;
    }
}