package LinkedList;

public class ReverseLinkedList {
    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
        }
    }

    public static Node reverse(Node head) {

        Node prev = null;
        Node curr = head;
        Node next = null;

        while (curr != null) {

            next = curr.next;       // Store the next node
            curr.next = prev;       // Reverse the link

            prev = curr;            // Move prev forward
            curr = next;            // Move curr forward
        }
        return prev;                // Prev pointer will point to the new head by the time the program finishes
    }

    public static void printList(Node head) {

        Node curr = head;

        while (curr != null) {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {

        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        System.out.println("Original Linked List:");
        printList(head);

        head = reverse(head);

        System.out.println("Reversed Linked List:");
        printList(head);
    }
}


/**

 Why do we use next = curr.next before reversing?
 Because when we execute: curr.next = prev;  we overwrite the original link.
 If we haven't stored the next node, we lose access to the remaining linked list.

 The pattern to remember:
 Node next = curr.next;
 curr.next = prev;
 prev = curr;
 curr = next;


 This four-line pattern is the heart of iterative linked list reversal.

 */