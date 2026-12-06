package LinkedList;
import java.util.HashMap;

public class CopyLLWithRandomPointers {
    static class Node {
        int val;
        Node next;
        Node random;

        Node(int val) {
            this.val = val;
        }
    }

    public static Node copyRandomList(Node head) {

        if (head == null) {                          /// Step 1: Handle an empty list
            return null;
        }

        HashMap<Node, Node> map = new HashMap<>();   /// Step 3: Create a HashMap

        Node newHead = new Node(head.val);          /// Step 3: Create the first node of the copied list

        Node oldTemp = head.next;                  /// Initialize oldTemp pointer to point to the next element
        Node newTemp = newHead;                    /// Initialize oldTemp pointer to point to head

        map.put(head, newHead);                    /// Store the head nodes in our Map

        // Step 4: Copy all nodes and their next connections
        while (oldTemp != null) {

            Node copyNode = new Node(oldTemp.val);   //  oldTemp points to Original Node 2

            map.put(oldTemp, copyNode);              //  So we create a Copy of Node 2 in our HashMap

            newTemp.next = copyNode;                 //  We then connect 1 with copyNode (2)

            oldTemp = oldTemp.next;                  //  oldTemp moves from Original 2 to Original 3.
            newTemp = newTemp.next;                  //  newTemp moves from Copy 1 to Copy 2.
        }

        // Step 5: Assign random pointers            // By this point, the first loop has copied every node and ends with oldTemp == null.

        oldTemp = head;                              // We need to start again from the beginning of both lists.
        newTemp = newHead;

        while (oldTemp != null) {    /// oldTemp.random points to original Node 3; look up its copy in the map and assign it to newTemp.random.

            newTemp.random = map.get(oldTemp.random);  // oldTemp.random here, we are finding the node that the original random pointer points to,  looking up its copy in the HashMap which is 3, and assigning that copy to the new node's random pointer i.e to 1

            oldTemp = oldTemp.next;        // oldTemp moves to Original Node 2.
            newTemp = newTemp.next;        // newTemp moves to Copy Node 2.
        }

        // Step 6: Return the copied list.
        return newHead;
        /**  newHead is the starting node of the newly created copied list.
             We return it so the caller can access the entire copied list through its NEXT connections. */
    }

    // Print the list
    public static void printList(Node head) {

        Node temp = head;          //  We use temp so we don't move or lose our actual head. Basically our head will keep changing to find the random pointers in every Node.

        while (temp != null) {     //  We keep printing nodes until we reach the end of the linked list.
            int randomValue;

            if (temp.random == null) {
                randomValue = -1;                 //  If the node's random pointer is null, print -1.
            } else {
                randomValue = temp.random.val;    //  Otherwise, print the value of the node that its random pointer points to.
            }

            System.out.println("Node: " + temp.val + ", Random: " + randomValue);

            temp = temp.next;     // Move to the next node.
        }
    }

    public static void main(String[] args) {

        // Original list:
        // 1 -> 2 -> 3
        //
        // Random pointers:
        // 1 -> 3
        // 2 -> 1
        // 3 -> 2

        Node head = new Node(1);
        Node second = new Node(2);
        Node third = new Node(3);

        head.next = second;
        second.next = third;

        head.random = third;
        second.random = head;
        third.random = second;

        System.out.println("Original List:");
        printList(head);

        Node copiedHead = copyRandomList(head);

        System.out.println("\nCopied List:");
        printList(copiedHead);
    }
}
/**

 Complexity:  Time: O(n)  Auxiliary space: O(n)
 I use a HashMap to store the mapping between each original node and its corresponding copied node.
 In the first traversal, I create all the copied nodes and establish their next pointers.
 In the second traversal, I assign the random pointers using the HashMap.


 Finally, I return the head of the copied list so the caller can access the entire copied list through its NEXT connections.





 */