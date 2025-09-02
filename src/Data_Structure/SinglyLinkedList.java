package Data_Structure;

// Creating a node
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedList {
    Node head;

    // Insert node at end
    public void insert(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode; // first node
            return;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next; // move till last
        }
        current.next = newNode;
    }

    // Insert at pos
    public void insertAtPos(int data, int position) {
        Node newNode = new Node(data);

        if (position == 0) { // Insert at head
            newNode.next = head;
            head = newNode;
            return;
        }

        Node current = head;
        for (int i = 0; current != null && i < position - 1; i++) {
            current = current.next;
        }

        if (current == null) {
            System.out.println("Position out of bounds!");
            return;
        }

        newNode.next = current.next;
        current.next = newNode;
    }

    // Display the list
    public void display() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }
}

public class SinglyLinkedList {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        list.insert(10);
        list.insert(20);
        list.insert(30);

        list.insertAtPos(15, 1);

        list.display();
    }
}
