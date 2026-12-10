package basics;

/**
 * Stack example: each thread has its own stack holding method frames, primitive locals
 * ({@code int a}) and object REFERENCES ({@code Student s}); the Student object itself lives
 * in the heap.
 */
public class R12_Stack {

//    Each thread gets its own stack.
//    Stores:
//    Primitive variables (e.g., int x = 5)
//    References to objects (but not the object itself)
//    Method call frames
//Considered faster

    void test() {
        int a = 10; // stored in stack
        Student s = new Student(); // 's' stored in stack, object in heap
    }
}

class Student{}
