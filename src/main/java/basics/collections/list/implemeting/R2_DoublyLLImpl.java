package basics.collections.list.implemeting;

/**
 * Placeholder for a doubly linked list implementation. Only the {@link DoublyNode}
 * blueprint (prev/next pointers) is defined; insert/delete/print are left as an
 * exercise. Compare with {@code R1_SinglyListImpl}.
 */
public class R2_DoublyLLImpl {
    public static void main(String[] args) {

    }
}

//BluePrint
class DoublyNode {
    int data;
    DoublyNode prev, next;

    DoublyNode(int data) {
        this.data = data;
        this.prev = this.next = null;
    }
}
