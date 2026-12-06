package LinkedList;
import java.util.HashMap;

public class test {
    static class Node{
        int key;
        int value;
        Node prev, next;
        Node(int key, int value){
            this.value = value;
            this.key = key;
        }
    }
    public int capacity;
    public HashMap<Integer, Node> map;
    Node head, tail;

    public test (int capacity){
        if (capacity <= 0 ){
            throw new IllegalArgumentException("Capacity has to be positive");
        }
        this.capacity = capacity;
        this.map = new HashMap<>();
        head = new Node(-1,-1);
        tail = new Node(-1,-1);

        head.next = tail;     // form the connection both ways
        tail.prev = head;
    }

    public void put (int key, int value){
        // Case 1
        if(map.containsKey(key)){
            Node oldNode = map.get(key);
            delete(oldNode);
            map.remove(key);
        }
        if(capacity == map.size()){
            Node LRUNode = tail.prev;
            delete(LRUNode);
            map.remove(LRUNode.key);
        }
        Node newNode = new Node (key, value);
        addNode(newNode);
        map.put(key, newNode);
    }

    private void addNode(Node newNode) {

        Node oldNext = head.next;            /// First we save the value by starting from head

        head.next = newNode;
        oldNext.prev = newNode;

        newNode.prev = head;
        newNode.next = oldNext;
    }

    private void delete(Node oldNode) {
        Node oldPrev = oldNode.prev;
        Node oldNext = oldNode.next;    // OldNode has the only valid value here

        oldPrev.next = oldNext;
        oldNext.prev = oldPrev;
    }
    private int get(int key){
        if(!map.containsKey(key)){
            return -1;
        }
        Node oldNode = map.get(key);       // Once we have found the key we need to move the Node from LRU to MRU

        delete(oldNode);
        addNode(oldNode);

        return oldNode.value;
    }

    public static void main(String[] args) {

        test cache = new test (2);
        cache.put(1,10);
        cache.put(2,20);
        System.out.println(cache.get(1));
        cache.put(3,30);
        System.out.println(cache.get(2));
        cache.put(4,40);
        System.out.println(cache.get(1));
        System.out.println(cache.get(3));
        System.out.println(cache.get(4));

    }

}
