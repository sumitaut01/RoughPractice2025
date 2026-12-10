package basics.datastructure;

//A stack is a Last In, First Out (LIFO) data structure.
//
//        Think of:
//        A pile of books → you add and remove only from the top
//
//        Push = add to top, Pop = remove from top

/**
 * Skeleton of an array-backed stack (LIFO): fields for the array, capacity and
 * {@code top} (starting at -1), but push/pop/peek/isEmpty are empty stubs.
 *
 * <p>Hints for completing it: push checks {@code top == capacity-1} then
 * {@code stk[++top] = value}; pop returns {@code stk[top--]}; peek returns
 * {@code stk[top]}; isEmpty returns {@code top == -1}.
 */
public class R1_ArrayasStack {

    int []stk;
    int capacity;
    int top;

    R1_ArrayasStack(int capacity){
        stk=new int[capacity];
        top=-1;
    }

    public void push(){

    }

    public void pop(){

    }

    public void peek(){

    }

    public void isEmpty(){

    }

}
