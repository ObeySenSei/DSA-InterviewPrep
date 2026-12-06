package LinkedList;
import java.util.HashMap;

public class test {
    static class Node {
        int value;
        Node next, random;

        Node(int value) {
            this.value = value;
        }
    }
    public static Node copiedRandomPointers(Node head){

        if(head == null) return null;

        HashMap<Node,Node> map = new HashMap<>();

        Node newHead = new Node(head.value);           // Here we have created a new head for our copied LL

        Node oldTemp = head.next;   // will point to the next element of the original LL
        Node newTemp = newHead;     // will point to the current head of the new LL.

        map.put(head,newHead);      // Store both the heads of old and new LL in our H-Map.

        while(oldTemp != null){
            Node copyNode = new Node(oldTemp.value);
            map.put(oldTemp,copyNode);                 // Store 13,13

            newTemp.next = copyNode;         // 1 connects with 2.

            oldTemp = oldTemp.next;
            newTemp = newTemp.next;
        }
        // Re-Assign random pointers

        oldTemp = head;
        newTemp = newHead;

        while(newTemp != null){
            newTemp.random = map.get(oldTemp.random);
            oldTemp = oldTemp.next;
            newTemp = newTemp.next;
        }
        return head;
    }
    public static void print(Node head){
        Node temp = head;

        while(temp != null){
            int randomValue;
            if(temp.random == null){
                randomValue = -1;
            } else {
                randomValue = temp.random.value;
            }
            System.out.println("Node: " + temp.value + " Random Pointer: " + randomValue);
            temp = temp.next;
       }

    }

    public static void main(String[] args) {
        Node head = new Node(1);
        Node second = new Node(2);
        Node third = new Node(3);

        head.next = second;
        second.next = third;

        head.random = third;
        second.random = head;
        third.random = second;

        System.out.println("Original LL: ");
        print(head);

        Node copied =  copiedRandomPointers(head);

        System.out.println("Original LL: ");
        print(copied);
    }
}

