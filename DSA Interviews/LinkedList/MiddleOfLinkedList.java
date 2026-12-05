package LinkedList;

public class MiddleOfLinkedList {
    static class Node {
        int value;
        Node next;
        Node (int value){
            this.value = value;
        }
    }
    public static Node middleNode (Node head){
        int size = 0;
        Node current = head;

        while (current != null){
            size++;
            current = current.next;
        }

        current = head;                 // current  = 1;
        int mid = (size / 2) + 1;

/**  int i = 1 is used because mid is a 1-based position, not a 0-based index &
     the loop counts the steps required to reach mid starting from head (node #1). */

        for(int i = 1; i<mid; i++){
            current = current.next;     // curr moves from 1 to 2
        }
        return current;
    }

    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        Node mid = middleNode(head);
        System.out.println(mid.value);
    }
}
/**

 int i = 1 is used because mid is a 1-based position, not a 0-based index
 and the loop counts steps/positions starting from head (node #1).
 Our head is already at position 1 (node 1) before the for loop starts.

 If we start at i = 0 with i < mid (0, 1, 2), the loop runs 3 times instead of 2, landing on node 4 instead of 3. T

 "In a linked list, nodes aren't stored in contiguous memory like an array, so there's no index-based jumps like array.
 mid is just an integer position, whereas curr is a Node reference — so we have to traverse from head using
 .next pointers to reach that exact node in memory."


 Tortoise and Hare :
 "Instead of two passes (counting size, then walking to mid), we can find the middle in one pass using
 a slow pointer moving 1 step and a fast pointer moving 2 steps. When fast reaches the end, our slow pointer will be at the middle."

 */