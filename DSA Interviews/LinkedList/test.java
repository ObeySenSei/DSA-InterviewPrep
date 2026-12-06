package LinkedList;
import java.util.HashMap;

public class test {
    static class Node {
        int key, value;
        Node prev, next;

        Node (int key, int value){
            this.value = value;
            this.key = key;
        }
    }
    private int capacity;
    private HashMap<Integer,Node> map ;
    private Node head;
    private Node tail;

    public test (int capacity){
        this.capacity = capacity;
        map = new HashMap<>();
        head = new Node(-1,-1);
        tail = new Node(-1,-1);

        head.next = tail;
        tail.prev = head;
    }
    private void addNode(Node newNode){

        Node oldNext = head.next;      // Store the original next

        head.next = newNode;     // head will now point to new
        oldNext.prev = newNode;     // original will then point to new

        newNode.next = oldNext;
        newNode.prev = head;
    }
    private void delete (Node oldNode){
        Node oldPrev = oldNode.prev;
        Node oldNext = oldNode.next;

        oldNext.prev = oldNext;
        oldPrev.next = oldPrev;
    }
    private int get (int key){
        if(!map.containsKey(key)){
            return -1;
        }
        Node oldNode = map.get(key);
        // Then we need to move the Node from LRU to MRU
        delete(oldNode);
        addNode(oldNode);

        return oldNode.value;
    }

    public void put(int key, int value){
        if(map.containsKey(key)){
            Node oldNode = map.get(key);
            delete(oldNode);
            map.remove(key);
        }
        if (map.size() == capacity){   // Then we have to delete the Node at the Tail (LRU NODE)

            Node LRUNode = tail.prev;  // Say tail is (Dummy -1,-1) so Dummy.prev -> LRU Node
            map.remove(LRUNode.key);
            delete (LRUNode);
        }

        Node newNode = new Node (key, value);
        addNode(newNode);
        map.put(key,newNode);
    }

    public static void main(String[] args) {
        test cache = new LRUCache(2);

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
