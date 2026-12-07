package LinkedList;

public class test {
    static class Node {
        int value;
        Node next;
        Node(int value) {
            this.value = value;
        }
    }
    public static Node reverseGroup(Node head, int k){

        Node temp = head;
        int count = 0;

        while(count < k){
            if (temp == null){
                return head;
            }
            temp = temp.next;
            count++;
        }
        Node nextGroupHead = reverseGroup(temp,k);

        temp = head;
        count = 0;

        while (count < k){
            Node next = temp.next;
            temp.next = nextGroupHead;

            nextGroupHead = temp;
            temp = next;
            count ++;
        }
        return nextGroupHead;
    }
    public static void printList(Node head){
        Node current = head;

        while (current != null){
            System.out.print(current.value + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }


    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        int k = 3;

        System.out.println("Before Reversal: ");
        printList(head);

        System.out.println("After Reversal: ");
        printList(reverseGroup(head,k));
    }
}

