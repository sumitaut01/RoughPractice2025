package basics.collections.queue;

import java.util.ArrayDeque;
import java.util.Deque;

//Double ended queue
/**
 * Deque example: a double-ended queue, so you can add/remove at both ends.
 *
 * <p>ArrayDeque is the usual implementation. NOTE: the local variable uses the
 * raw Deque type here, which skips generics safety.
 */
public class R2_Deque {

    //public interface Deque<E>
    //extends java.util.Queue<E>, java.util.SequencedCollection<E>
    public static void main(String[] args) {

        Deque deque=new ArrayDeque();

        deque.add("sumit");
        deque.add("Amit");

    }
}
