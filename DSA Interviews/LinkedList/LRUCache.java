package LinkedList;
import java.util.HashMap;

public class LRUCache {
    static class Node {
        int key;
        int value;

        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }
    private int capacity;
    private HashMap<Integer, Node> map;
    private Node head;
    private Node tail;

    public LRUCache(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }

        this.capacity = capacity;    // We are storing the maximum number of elements the cache can hold.  Eg: test cache = new test(3);

        map = new HashMap<>();       // We create an empty HashMap to store key-node pairs.  Eg: Node(1, 10)

        head = new Node(-1, -1);     // Creating head and tail nodes with values initialized to (-1,-1) since the
        tail = new Node(-1, -1);     // don't represent actual cache entries. Dummy Nodes. When we insert actual elements, they go between head and tail.

        head.next = tail;
        tail.prev = head;            // Connecting head and tail. Initially, the cache is empty. There are no actual cache nodes between them yet.
    }

    private void addNode(Node newNode) {  /// Start from Head, save head.next = Old.

        Node oldNext = head.next;        ///  1 <-> 3. First we store 3 to insert 2 in the middle.    1.next = 3

        head.next = newNode;             /// Joining the connection of newNode with   head.next and OLDNext.prev
        oldNext.prev = newNode;          /// Then we rejoin 1.next to 2 (newNode). And 3.prev = 2

        newNode.next = oldNext;         /// Re-Joining the connection of newNode back to head and OLDNext.
        newNode.prev = head;            ///  2 joins 1  newNode.prev = head  &&  2 joins 3  newNode.next = oldNext.
    }

    // STEP 4: Delete a node
    private void delNode(Node oldNode) {  /// Tracker Concept

        Node oldPrev = oldNode.prev;       // First get them as trackers.  Old Prev - Node at front of the Node that is about to be deleted. ( Get the node immediately before oldNode say 1)
        Node oldNext = oldNode.next;       // Old Next - Node at back/right of the Node that is about to be deleted.  (Get the node immediately after oldNode say 3)

        oldPrev.next = oldNext;            // Connect the previous node (1) to the next node (3)
        oldNext.prev = oldPrev;            // Connect the next node (3) back to the previous node (1)
    }

    // STEP 5: Get value using key
    public int get(int key) {
        if (!map.containsKey(key)) return -1;

        Node oldNode = map.get(key);

        // Then we need to move the Node from LRU to MRU
        delNode(oldNode);                     // Removes (1,1) from LRU
        addNode(oldNode);            // Adds (1,1) to front MRU

        return oldNode.value;
    }
    /** We don't need to remove and reinsert the key-node entry in the HashMap because the node itself remains the same.
     I only update its position in the Doubly Linked List by removing it from its current position and moving it to the front.
     The HashMap already points to the correct node.  **/


    // STEP 6 & 7: Insert or update key-value pair
    public void put(int key, int value) {

        /// Case 1:
        if (map.containsKey(key)) {

            Node oldNode = map.get(key);
            delNode(oldNode);               // Delete the OldNode which contains the same Key Value from LL.
            map.remove(key);                // Also remove it from the Hashmap.
        }

        /// Case 2:
        if (map.size() == capacity) {

            Node LRUNode = tail.prev;     // If our Cache is full, we need to delete the Tail Node (LRU node) from our LL.

            map.remove(LRUNode.key);     // We are deleting the actual cache node immediately before the dummy tail (-1,-1)
            delNode(LRUNode);    // head <-> Node(3,30) <-> Node(2,20) <-> Node(1,10) <-> tail.  So tail.prev = Node 1,10.         head.next = Most Recently Used (Node 3,30)
        }                                // Why remove from H-Map ? Because we don't want the HashMap to contain a reference to a node that is no longer part of our cache.
                                         // Why from LL ? Because we don't want that node to remain connected to our linked list.


        /// Case 2: Else just insert a new node in our LL at the front.
        Node newNode = new Node(key, value);
        addNode(newNode);
        map.put(key, newNode);
    }


    public static void main(String[] args) {

        LRUCache cache = new LRUCache(2);

        cache.put(1, 10);
        cache.put(2, 20);

        System.out.println(cache.get(1)); // 10

        cache.put(3, 30);

        System.out.println(cache.get(2)); // -1

        cache.put(4, 40);

        System.out.println(cache.get(1)); // -1
        System.out.println(cache.get(3)); // 30
        System.out.println(cache.get(4)); // 40
    }
}
/**

 I would use a HashMap and a Doubly Linked List. The HashMap provides O(1) lookup, while the Doubly Linked List maintains
 the order of recently used elements. Whenever a key is accessed, I move its node to the front. (MRU)
 When the cache becomes full, I remove the node at the tail, which represents the (LRU) element.
 Both get and put operations take O(1) time.

 Delete Node DryRun : Suppose our linked list is:

 head <-> Node(3) <-> Node(2) <-> Node(1) <-> tail

            We want to delete Node(2).

 Step 1: To Get the previous and next nodes.
 Node oldPrev = oldNode.prev;
 Node oldNext = oldNode.next;

 Node(3) <-> [Node(2)] <-> Node(1)
 ↑                       ↑
 oldPrev                 oldNext

 Step 2: Connect the previous node to the next node. oldPrev.next = oldNext;
 Now Node(3) points forward to Node(1).

 Step 3: Connect the next node back to the previous node. oldNext.prev = oldPrev;
 Now Node(1) points backward to Node(3).





 Let's understand why capacity 0 creates a problem in your put() method.
 1. Normally, our cache has a positive capacity
 Suppose: LRUCache cache = new LRUCache(2);

 Initially, our Doubly Linked List looks like: head <-> tail

 After inserting two elements:  head <-> Node(2,20) <-> Node(1,10) <-> tail
 Now: Node LRUNode = tail.prev;

 Gives us Node(1,10), which is the actual least recently used node.
 Everything works correctly.

 2. What happens if capacity is 0?
 Suppose: LRUCache cache = new LRUCache(0);

 Our linked list is still: head <-> tail
 Now we call: cache.put(1, 10);

 Your code checks: if (map.size() == capacity)

 Both values are 0, so the condition is true.

 Then: Node LRUNode = tail.prev;


 But look at the linked list:  head <-> tail
                                 ↑
                               tail.prev
 tail.prev is the dummy head, not an actual cache node!

 Consequently: map.remove(LRUNode.key);


 Attempts to remove key -1, and:  delete(LRUNode);
 Attempts to delete the dummy head, which breaks our linked list.


 */
