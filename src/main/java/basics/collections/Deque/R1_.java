package basics.collections.Deque;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.LinkedBlockingDeque;

/**
 * Examples of {@link java.util.Deque} implementations. {@code Deque} extends
 * {@code Queue} and supports insertion/removal at both ends (stack or queue).
 *
 * <ul>
 *   <li>{@code ArrayDeque} - fast, array-backed, not thread-safe, no nulls.</li>
 *   <li>{@code ConcurrentLinkedDeque} - lock-free, thread-safe.</li>
 *   <li>{@code LinkedBlockingDeque} - blocking, thread-safe, good for producer/consumer.</li>
 *   <li>{@code LinkedList} - also implements Deque.</li>
 * </ul>
 *
 * <p>No operations are performed here; this file just records the options.
 */
public class R1_ {

    //public interface Deque<E>
    //extends java.util.Queue<E>, java.util.SequencedCollection<E>
    public static void main(String[] args) {
        Deque<String> deque=new ArrayDeque<>();
        Deque<String> deque2=new ConcurrentLinkedDeque<>();
        Deque<String> deque3=new LinkedBlockingDeque<>();
        Deque<String> deque4=new LinkedList<>();

    }
}
