package LinkedList;

public class MiddleOfLinkedListSlowFast  {
    static class Node {
        int value;
        Node next;
        Node (int value){
            this.value = value;
        }
    }
    private static Node middleNode(Node head) {

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;          // When fast reaches NULL, the slow pointer is guaranteed to point towards the Middle Node.
        }
        return slow;
    }

    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);     // Should give us the value of 7 if Node 4 contains 7.
        head.next.next.next.next = new Node(5);
        head.next.next.next.next.next = new Node(6);

       // We call middleNode(head) and store the returned node in a Node reference.

        Node mid = middleNode(head);
        System.out.println(mid.value);    ///  mid → reference to Node 4.  mid.value → the data stored inside Node 4.  mid.value = 4.
    }
}
