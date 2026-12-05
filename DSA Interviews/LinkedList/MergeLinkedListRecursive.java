package LinkedList;

public class MergeLinkedListRecursive {
    static class Node {
        int value;
        Node next;
        Node (int value){
            this.value = value;
        }
    }
    public static Node merge(Node head1, Node head2){
        if (head1.next == null) return head2;     // Basically we will return the remaining elements in Head2 if Head1 goes empty.
        if (head2.next == null) return head1;     // Basically we will return the remaining elements in Head1 if Head2 goes empty.

        // We then start comparing the current Nodes
        if(head1.value <= head2.value){
            head1.next = merge(head1.next , head2);
            return head1;                         // We return that head1 node. Rest we perform recursion on the remaining Nodes of LL1 and LL2
        }
        else {
            head2.next = merge(head1, head2.next);
            return head2;
        }
    }

    public static void printLL (Node head) {

        Node current = head;
        while (current != null){        /// As long as my current node contains a valid value !  null != null (false)	(loop stops)
            System.out.print(current.value + " -> ");
            current = current.next;
        }
        System.out.println("null");

    }

    public static void main(String[] args) {
        Node head1 = new Node(1);
        head1.next = new Node(3);
        head1.next.next = new Node(5);

        Node head2 = new Node(2);
        head2.next = new Node(4);
        head2.next.next = new Node(6);
        head2.next.next.next = new Node(7);

        Node mergeHead = merge(head1, head2);
        printLL(mergeHead);
    }
}
