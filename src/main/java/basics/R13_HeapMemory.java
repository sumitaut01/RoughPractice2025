package basics;

/**
 * Heap example: the reference {@code s1} lives on the stack, but the {@code Student1} object
 * (and its {@code age} field) lives on the shared, GC-managed heap. Contrast this with
 * {@link R12_Stack}.
 */
public class R13_HeapMemory {
//    Shared across all threads.
//    Stores:
//    Objects (created via new)
//    Instance variables
//    Static variables
//    Managed by the Garbage Collector

//    Memory	Stores	Lifetime	Access
//    Stack	Local variables, references	Short (method scope)	Fast
//    Heap	Actual objects	Long (GC decides)	Slower

    public static void main(String[] args) {
        int x = 5;                  // Stack
        Student1 s1 = new Student1(); // Stack + Heap
        s1.age = 25;               // Heap
    }
}

class Student1 {
    int age;
}
