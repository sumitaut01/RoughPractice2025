package basics;

/**
 * Stack vs. heap reference table (kept as an empty note class): the stack holds method frames
 * and local variables/references (small, fast, per-thread), while the heap holds actual
 * objects and instance variables (large, GC-managed, shared). See
 * {@link R12_Stack} and {@link R13_HeapMemory} for concrete examples.
 */
public class R11_StackVsHeap {
//    Feature	Stack	Heap
//    Used for	Method calls and local variables====	Objects and instance variables
//    Memory Size	Small	=====Large
//    Lifetime	Short (tied to method execution)====	Long (until garbage collected)
//    Access Speed	Faster===	Slower
//    Managed by	JVM (automatically via call stack)	==JVM (with Garbage Collector)
//    Thread Safety	Yes (each thread has its own stack)	==No (needs synchronization if shared)
//    Stores	Primitives, references	Actual object data (and static variables)
//    Example	int x = 10;	new Student()

}
