package LinkedList;

public class RemoveCycle {
    static class Node {
        int value;
        Node next;
        Node (int value){
            this.value = value;
        }
    }
    public static Node removeCycle(Node head) {
        Node slow = head;
        Node fast = head;
        boolean cycleExist = false;

        while (fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast){                ///  Notice that we use slow == fast, not slow.data == fast.data.
                cycleExist = true;            ///  We compare the node references, not their stored values.
            break;
            }
        }

        if (!cycleExist){        //  If cycleExists is false, !false = true
            return head;         //  means No cycle exists, so return the original head.
        }

        /** Step 2: Find the starting node of the cycle. Remember before reaching this code,
        Floyd's algorithm has already detected a cycle and slow and fast have met at some node (5) inside that cycle.
        We have found node 2, which is the starting node of the cycle. Why do we do this?
        Because we need to identify exactly where the cycle begins before removing it.  **/

        slow = head;

        while (slow != fast){    // (slow = 2, fast = 5)   1.next != 5.next  ->  2==2    We have found the STARTING NODE of the cycle.
            slow = slow.next;     // -> 2
            fast = fast.next;     // -> 2   By the end of this loop, both slow and fast point to node 2, which is the starting node of the cycle.
        }


        /// Step 3: This finds node 5, the last node in the cycle, and disconnects its link to node 2. We use Node 2 as a reference to remove the cycle.


        Node temp = slow;
        while (temp.next != slow){  // (2.next != 2)  ->  (3 != 2)   finally stops at (5.next != 2) since, after that  (2 != 2)
            temp = temp.next;       // temp starts at node 2. It travels through nodes 3, 4 and 5.
        }
        temp.next = null;           // breaks the link of 5 with 2 to point towards NULL;

        return head;                // Returns the reference to the first node of the linked list (1). We are returning the starting node, from which we can access the entire list.
    }

    public static void printList(Node head){
        Node current = head;

        while (current != null){            // As long as my node contains a valid value
            System.out.print(current.value + " -> ");
            current = current.next;         // Keep iterating over the next Nodes in the LL
        }
        System.out.println("null");
    }

    public static void main(String[] args) {

        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node (3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        // Create a cycle: 5 points back to 2
        head.next.next.next.next.next = head.next;

        removeCycle(head);
        printList(head);

    }
}
