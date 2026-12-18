package Chapter02.Java_Collection_Framework.LinkedList02;

public class MyLinkedList {

    class Node {
        String data;
        Node next;

        Node(String value) {
            data = value;
            next = null;
        }
    }

    Node head;

    // add first method
    public void addFirst(String data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        newNode.next = head;
        head = newNode;

    }

    // add last mathod
    public void addLast(String data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;

    }

    // Remove first
    public void removeFirst() {
        if (head == null) {
            System.out.println("List is Empty");
            return;
        }
        head = head.next;

    }

    // Remove Last Node
    public void removeLast() {
        if (head == null) {
            System.out.println("List is Empty");
            return;
        }

        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }

        temp.next = null;
    }

    // get First
    public void getFirst() {
        System.out.println("first data = " + head.data);
    }

    // Get Last
    public void getLast() {
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        System.out.println("last data = " + temp.data);
    }

    // display
    public void show() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        MyLinkedList list = new MyLinkedList();
        list.addFirst("2");
        list.addFirst("3");
        list.addLast("4");
        // list.removeFirst();
        // list.removeLast();
        list.show();
        list.getFirst();
        list.getLast();

    }
}
