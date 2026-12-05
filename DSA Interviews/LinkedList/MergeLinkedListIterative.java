package LinkedList;

public class MergeLinkedListIterative {
    static class Node {
        int value;
        Node next;
        Node (int value){
            this.value = value;
        }
    }
    public static Node merge (Node head1, Node head2){

        Node dummy = new Node(-1);     // Create a dummy pointer which points to our Merged LL initially pointing to a default value
        Node current = dummy;                // Current now points to dummy -1

        while (head1 != null && head2 != null){

            if(head1.value <= head2.value){
                current.next = head1;       // Current pointer of our merged LL points to 1.
                head1 = head1.next;         // Points to 3
            }
            else {
                current.next = head2;
                head2 = head2.next;
            }
            current = current.next;         // Then we finally update current to 1 ?
        }

        ///  Attach remaining Nodes on either LL
        if (head1 != null){
            current.next = head1;
        }
        if (head2 != null){
            current.next = head2;           // Here 5.next becomes 6
        }
        return dummy.next;                  //  merge returns dummy.next, which is node 1.
    }
    public static void printLL (Node head){

        Node current = head;

        while (current != null){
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

        Node mergeHead = merge(head1, head2);
        printLL(mergeHead);
    }
}
