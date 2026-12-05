package LinkedList;
public class FlattenDoublyLinkedListOptimized {

    static class Node {
        int data;
        Node prev;
        Node next;
        Node child;

        Node(int data) {
            this.data = data;
        }
    }

    // Returns the tail of the flattened list
    private static Node flattenTail(Node head) {

        if (head == null) {
            return null;
        }

        Node current = head;
        Node tail = head;

        while (current != null) {

            if (current.child != null) {

                // Store the original next node
                Node nextNode = current.next;

                // Recursively flatten the child list
                Node childHead = current.child;
                Node childTail = flattenTail(childHead);

                // Connect current node to child list
                current.next = childHead;
                childHead.prev = current;

                // Remove child pointer
                current.child = null;

                // Connect child tail to original next node
                if (nextNode != null) {

                    childTail.next = nextNode;
                    nextNode.prev = childTail;

                    current = nextNode;

                } else {

                    // Child list is the end of the flattened list
                    tail = childTail;
                    break;
                }

            } else {

                tail = current;
                current = current.next;
            }
        }

        return tail;
    }

    public static Node flatten(Node head) {
        flattenTail(head);
        return head;
    }

    public static void printList(Node head) {

        Node current = head;

        while (current != null) {
            System.out.print(current.data + " ⇄ ");
            current = current.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {

        Node head = new Node(1);

        head.next = new Node(2);
        head.next.prev = head;

        head.next.next = new Node(3);
        head.next.next.prev = head.next;

        head.next.next.next = new Node(4);
        head.next.next.next.prev = head.next.next;

        head.next.next.next.next = new Node(5);
        head.next.next.next.next.prev = head.next.next.next;

        // Child list: 7 ⇄ 8 ⇄ 9
        Node child1 = new Node(7);
        child1.next = new Node(8);
        child1.next.prev = child1;

        child1.next.next = new Node(9);
        child1.next.next.prev = child1.next;

        // Nested child: 11 ⇄ 12
        Node child2 = new Node(11);
        child2.next = new Node(12);
        child2.next.prev = child2;

        head.next.child = child1;
        child1.next.child = child2;

        Node flattenedHead = flatten(head);

        printList(flattenedHead);
    }
}
