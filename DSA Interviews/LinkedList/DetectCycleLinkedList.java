package LinkedList;

public class DetectCycleLinkedList {
    static class Node {
        int value;
        Node next;
        Node (int value){
            this.value = value;
        }
    }
    public static boolean hasCycle(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast){          ///  Notice that we use slow == fast, not slow.data == fast.data.
                return true;            ///  We compare the node references, not their stored values.
            }
        }
        return false;
    }

    public static void main(String[] args) {

        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        // Create a cycle: 5 points back to 2
        head.next.next.next.next.next = head.next;

        if (hasCycle(head)) {
            System.out.println("Cycle exists in the Linked List!");
        } else {
            System.out.println("Cycle does not exists in the Linked List!");
        }
    }
}
