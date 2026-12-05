package LinkedList;

public class FlattenDoublyLinkedList {
    static class Node {
        int data;
        Node prev;
        Node next;
        Node child;

        Node(int data) {
            this.data = data;
        }
    }

    private static Node flatten(Node head) {
        if(head == null) return head;   // linked list is empty, return null because there is nothing to flatten. This is called a base case or null check.

        Node current = head;

        while (current != null){

            if (current.child != null) {           /// If there exists a child of current

            // Step 1: Flatten the Child nodes
                Node next = current.next;                       // Store the value of the original next node, to which our tail will be joined.
                current.next = flatten(current.child);    // If my current has a child, then flatten that entire level.
                current.next.prev = current;                    // Establish the two-way link
                current.child = null;                           // Remove the child pointer   (6 points to null, prev was pointing to 7)

                // Step 2: Find the Tail Node of Child (8)
                while (current.next != null){                   // As long as a valid pointer exists;
                    current = current.next;                     // This will give us the tail 8.
                }

                // Step 3: Connect the Tail Node with the Stored next node
                if (next != null){             // If a valid value exists in next.
                    current.next = next;       // 8 links with 4              (8.next = 4)
                    next.prev = current;       // 4 then links back with 8    (4.prev = 8)
                }

            } else {
                current = current.next;           /// If no child exists, just move to the next node. This is the other block of our if statement
            }
        }
        return head;
    }

    public static void main(String[] args) {

        // First level: 1 ⇄ 2 ⇄ 3 ⇄ 4 ⇄ 5
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.prev = head;

        head.next.next = new Node(3);
        head.next.next.prev = head.next;

        head.next.next.next = new Node(4);
        head.next.next.next.prev = head.next.next;

        head.next.next.next.next = new Node(5);
        head.next.next.next.next.prev = head.next.next.next;

        // Second level: 7 ⇄ 8 ⇄ 9
        Node child1 = new Node(7);
        child1.next = new Node(8);
        child1.next.prev = child1;

        child1.next.next = new Node(9);
        child1.next.next.prev = child1.next;

        // Third level: 11 ⇄ 12
        Node child2 = new Node(11);
        child2.next = new Node(12);
        child2.next.prev = child2;

        // Connect child pointers
        head.next.child = child1;           // Node 2 → child 7
        child1.next.child = child2;         // Node 8 → child 11

        Node flattenedHead = flatten(head);

        System.out.println("Flattened List:");
        printList(flattenedHead);
    }

    private static void printList(Node head) {
        Node current = head;

        while (current != null){
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");

    }
}

/**

 Time: O(n²) worst case due to repeatedly finding the child-list tail.
 Auxiliary space: O(d), where d is the maximum nesting depth of recursion.

 1 ⇄ 2 ⇄ 3 ⇄ 4 ⇄ 5 ⇄ 6
          |
         7 ⇄ 8 ⇄ 9 ⇄ 10
             |
            11 ⇄ 12

 */