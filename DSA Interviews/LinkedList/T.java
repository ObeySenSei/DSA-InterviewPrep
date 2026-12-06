
package LinkedList;

import java.util.HashMap;

public class L{

    // STEP 1: Create Node class
    static class Node {
        int key, value;
        Node prev, next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private int capacity;

    // STEP 2: Initialize the cache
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

    // STEP 3: Add node immediately after head
    private void addNode(Node newNode) {

        Node oldNext = head.next;

        head.next = newNode;
        oldNext.prev = newNode;

        newNode.next = oldNext;
        newNode.prev = head;
    }

    // STEP 4: Delete a node
    private void delNode(Node oldNode) {

        Node oldPrev = oldNode.prev;
        Node oldNext = oldNode.next;

        oldPrev.next = oldNext;
        oldNext.prev = oldPrev;
    }

    // STEP 5: Get value using key
    public int get(int key) {

        if (!map.containsKey(key)) {
            return -1;
        }

        Node oldNode = map.get(key);

        delNode(oldNode);
        addNode(oldNode);

        return oldNode.value;
    }

    // STEP 6 & 7: Insert or update key-value pair
    public void put(int key, int value) {

        if (map.containsKey(key)) {

            Node oldNode = map.get(key);

            delNode(oldNode);
            map.remove(key);
        }

        if (map.size() == capacity) {

            Node lruNode = tail.prev;

            map.remove(lruNode.key);
            delNode(lruNode);
        }

        Node newNode = new Node(key, value);

        addNode(newNode);

        map.put(key, newNode);
    }

    // Main method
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
