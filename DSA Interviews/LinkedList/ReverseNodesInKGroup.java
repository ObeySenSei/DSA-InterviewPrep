package LinkedList;

public class ReverseNodesInKGroup {
    static class Node {
        int val;
        Node next;
        Node(int val) {
            this.val = val;
        }
    }

    private static Node reverseGroup(Node head, int k) {
        Node temp = head;
        int count = 0;

        while(count < k) {                      // Check if k nodes exists
            if (temp == null) return head;      // Means the current group doesn't contain k nodes.  Step 3 (count = 2, less than 3): 3 is not null, temp moves to 4, count becomes 3.
                                                // Exit (count = 3): Loop ends cleanly. At least 3 nodes exist (temp now points to node 4, the start of the next group).
            temp = temp.next;                   // for the next group, temp == null is true, so it returns head (4) without reversing the incomplete group.
            count++;
        }

        ///  Recursively reverse from temp (the start of the next group)
        Node nextGroupHead = reverseGroup( temp, k);        // Here we will get the Node that sits at the head after that group has been Reversed. Initially temp will be pointing to the HEAD of the next group.


        /// Reverse current k-node group and link its tail to nextGroupHead
        temp = head; count = 0;

        while(count < k){
            Node next = temp.next;          // Save the next immediate value after Temp
            temp.next = nextGroupHead;      // Make temp point towards the start Node of the new group

            nextGroupHead = temp;           // Make 4 point back to 1. 1 will be the newNextStart
            temp = next;                    // temp = 2 (temp advances to next)

            count ++;                       // Reversed group: 3 -> 2 -> 1 -> nextGroupHead     temp = 4 (start of the next group 4 -> 5)
        }
        return nextGroupHead;     // We return nextGroupHead because after the loop finishes, nextGroupHead holds the new head of the entire
                                  // reversed group (for example, node 3 in 3 -> 2 -> 1 -> ...), whereas head still points to the old start
                                  //  of the group (node 1, which is now at the tail).
    }

    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        int k = 3;

        System.out.println("Original Linked List");
        printList(head);

        System.out.println("After Reversing in K-Groups:");
        printList(reverseGroup(head,k));
    }

    private static void printList(Node head) {
        Node curr = head;

        while (curr != null) {
            System.out.print(curr.val + " -> ");
            curr = curr.next;
        }

        System.out.println("null");
    }
}
/**

 Interview point: We reverse the links between nodes, not the data stored inside the nodes.

 Before reversing, I recursively solve the rest of the list and store its head in nextGroupHead.
 As I reverse the current k nodes, each node gets prepended to nextGroupHead so the original head ends up pointing directly to the next group.
 When the loop finishes, nextGroupHead has shifted to the new front of the reversed group, so I return it to connect with the previous group.

 Key Points If They Probe Further:
 Why 1 connects automatically ?
 In iteration 1, head.next = nextGroupHead links the old head (now the tail of the reversed group) to the next group in one step.

 Why not return head?
 Head is now at the end of the k-group, while nextGroupHead tracks the moving front (1 -> 2 -> 3).

 Time & Space: O(n) time (each node is visited twice: once to check k length, once to reverse) and O(n/k) recursion stack space.




 Setup Before Loop temp = 1 (head) count = 0
 nextGroupHead = nextGroupHead (the head of the next group or tail link passed in)

 Loop Execution
 Iteration 1 (count = 0, less than 3)
 next = 2 (1.next)

 1.next = nextGroupHead (1 now links to the next group)

 nextGroupHead = 1 (1 becomes the front of the reversed nodes so far)
 temp = 2 (temp advances to next)
 count becomes 1
 Iteration 2 (count = 1, less than 3)
 next = 3 (2.next)

 2.next = 1 (2 points back to 1)

 nextGroupHead = 2 (2 becomes the front of the reversed nodes so far)
 temp = 3 (temp advances to next)
 count becomes 2
 Iteration 3 (count = 2, less than 3)
 next = 4 (3.next)

 3.next = 2 (3 points back to 2)

 nextGroupHead = 3 (3 becomes the new head of this reversed group)
 temp = 4 (temp advances to next)
 count becomes 3
 Loop Exit (count = 3, not less than 3)

 */