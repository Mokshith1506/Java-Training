package Data_Structure;

import java.util.Scanner;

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

    // Delete at head
    void deleteAtHead() {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }
        Node toDelete = head;
        head = head.next;
        toDelete = null; // Let Garbage Collector clean it
    }


    void deleteByValue(int val) {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }

        if (head.data == val) {
            head = head.next;
            return;
        }

        Node current = head;
        while (current.next != null && current.next.data != val) {
            current = current.next;
        }

        if (current.next == null) {
            System.out.println("Value not found");
            return;
        }

        current.next = current.next.next;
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
        list.insert(40);
        list.insert(50);
        list.insert(60);

        list.insertAtPos(15, 1);  // insert at position

        list.deleteAtHead();      // delete head

        System.out.println("Enter the value to be deleted from the list :");
        Scanner sc = new Scanner(System.in);
        int deldata = sc.nextInt();
        list.deleteByValue(deldata);   // delete by value

        list.display();
    }
}
