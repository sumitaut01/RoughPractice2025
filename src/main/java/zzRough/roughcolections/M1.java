package zzRough.roughcolections;

/**
 * Simple model bean used to practice sorting. It holds a name and an age and
 * implements {@link Comparable} so {@link java.util.Collections#sort} can order
 * {@code M1} objects by age in descending order.
 */
public class M1 implements Comparable<M1>{

    String name;
    Integer age; // Integer (not int) so compareTo can call age.compareTo(...)

    @Override
    public String toString() {
        return "M1{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    public  M1(String name, Integer age){
        this.name=name;
        this.age=age;
    }

    @Override
    public int compareTo(M1 o) {
        // The leading minus reverses the natural age order -> descending.
        return -this.age.compareTo(o.age);
    }
}

