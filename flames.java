import java.util.Scanner;
class Node {
    char data;
    Node next;

    Node(char data) {
        this.data = data;
        this.next = null;
    }
}

class CircularLinkedList {
    Node head = null;
    Node tail = null;
    int size = 0;

    // Insert at end
    void insert(char ch) {
        Node newNode = new Node(ch);

        if (head == null) {
            head = tail = newNode;
            tail.next = head;
        } else {
            tail.next = newNode;
            tail = newNode;
            tail.next = head;
        }
        size++;
    }
    

    // Delete a node
    void delete(Node prev, Node current) {
        if (current == head) {
            head = head.next;
            tail.next = head;
        } else if (current == tail) {
            tail = prev;
            tail.next = head;
        } else {
            prev.next = current.next;
        }
        size--;
    }

    // Play FLAMES
    char play(int count) {
        Node current = head;
        Node prev = tail;

        while (size > 1) {// “Keep deleting nodes until only one node is left.”
            for (int i = 1; i < count; i++) {
                prev = current;
                current = current.next;
            }

            delete(prev, current);
            current = prev.next;
        }

        return head.data;
    }
}

public class flames {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first name: ");
        String name1 = sc.nextLine().toLowerCase().replaceAll(" ", "");

        System.out.print("Enter second name: ");
        String name2 = sc.nextLine().toLowerCase().replaceAll(" ", "");

        // Remove common characters
        StringBuilder sb1 = new StringBuilder(name1);
        StringBuilder sb2 = new StringBuilder(name2);

        for (int i = 0; i < sb1.length(); i++) {
            for (int j = 0; j < sb2.length(); j++) {
                if (sb1.charAt(i) == sb2.charAt(j)) {
                    sb2.deleteCharAt(j);
                    sb1.deleteCharAt(i);
                    i--;
                    break;
                }
            }
        }

        int count = sb1.length() + sb2.length();

        CircularLinkedList list = new CircularLinkedList();
        list.insert('F');
        list.insert('L');
        list.insert('A');
        list.insert('M');
        list.insert('E');
        list.insert('S');

        char result = list.play(count);

        switch (result) {
            case 'F': System.out.println("Friends"); break;
            case 'L': System.out.println("Love"); break;
            case 'A': System.out.println("Affection"); break;
            case 'M': System.out.println("Marriage"); break;
            case 'E': System.out.println("Enemies"); break;
            case 'S': System.out.println("Siblings"); break;
        }
    }
}