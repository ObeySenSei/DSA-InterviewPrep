package LinkedList;

public class test {
    static class Node {
        int value;
        Node next;

        Node (int value){
            this.value = value;
        }
    }
    public static Node reverse (Node head){
        Node prev = null;
        Node current = head;   // Should be pointing to the head initially
        Node next = null;

        while(current != null){  // current is bound to reach null by the time the LL is reversed

            next = current.next;
            current.next = prev;  // establish the link

            prev = current;
            current = next;
        }
        return prev;   // Previous will point to the new head by the time the program finishes
    }
    public static void print(Node head){
        Node current = head;

        while(current != null){
            System.out.print(current.value + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        System.out.println("Original");
        print(head);

        head = reverse(head);

        System.out.println("After Reversing");
        print(head);
    }
}
