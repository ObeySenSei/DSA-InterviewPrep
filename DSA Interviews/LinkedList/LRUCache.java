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

        this.capacity = capacity;

        map = new HashMap<>();

        head = new Node(-1, -1);
        tail = new Node(-1, -1);

        head.next = tail;
        tail.prev = head;
    }

    // Remove a node from the doubly linked list
    private void removeNode(Node node) {

        Node previousNode = node.prev;
        Node nextNode = node.next;

        previousNode.next = nextNode;
        nextNode.prev = previousNode;
    }

    // Insert a node immediately after head
    private void insertAtFront(Node node) {

        Node firstNode = head.next;

        head.next = node;
        node.prev = head;

        node.next = firstNode;
        firstNode.prev = node;
    }

    // Get the value of a key
    public int get(int key) {

        if (!map.containsKey(key)) {
            return -1;
        }

        Node node = map.get(key);

        // This key has been recently used.
        removeNode(node);
        insertAtFront(node);

        return node.value;
    }

    // Insert or update a key-value pair
    public void put(int key, int value) {

        // If key already exists
        if (map.containsKey(key)) {

            Node existingNode = map.get(key);
            existingNode.value = value;

            removeNode(existingNode);
            insertAtFront(existingNode);

            return;
        }

        // If cache is full
        if (map.size() == capacity) {

            Node leastRecentlyUsed = tail.prev;
            removeNode(leastRecentlyUsed);
            map.remove(leastRecentlyUsed.key);
        }

        // Create a new node
        Node newNode = new Node(key, value);
        insertAtFront(newNode);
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
