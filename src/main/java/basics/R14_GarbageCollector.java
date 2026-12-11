package basics;

/**
 * Shows how an object becomes eligible for garbage collection. A {@code Dummy} object is
 * created, mutated, then its reference is set to {@code null}; with no reference pointing
 * to it, the GC can reclaim it later. The in-class comments explain what GC does.
 */
public class R14_GarbageCollector {
//    Garbage Collection (GC) is the process of automatically
//    identifying and removing objects from heap memory that are no longer used — to free up space and avoid memory leaks.

    public static void main(String[] args) {
        Dummy obj=new Dummy();
        System.out.println(obj.name);
        obj.name="sumit";
        System.out.println(obj.name);
        obj=null; // no reference points to the object now, so it becomes eligible for GC
    }


}

class Dummy{
   public String name="dummy";
}
