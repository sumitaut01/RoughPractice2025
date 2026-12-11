package basics.comparablecomparable.rough;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Comparator by worker name built as a lambda ({@code xx}). NOTE: it is created but never
 * applied - the list is only printed unsorted, so this file does not actually demonstrate
 * sorting.
 */
public class Demo {

    public static void main(String[] args) {

        Comparator<Work> xx = (a,b)->a.worker.compareTo(b.worker);

        List<Work> nlst=new ArrayList<>();
        nlst.add(new Work("Sumit",20));
        nlst.add(new Work("Amit",320));
        nlst.add(new Work("Dabar",120));

        System.out.println(nlst);//[Work{worker='Sumit', salary=20}, Work{worker='Amit', salary=320}, Work{worker='Dabar', salary=120}]

    }

}

/**
 * Simple value object used by {@link Demo}: a worker name and salary, with a
 * {@code toString} so the list prints readably.
 */
class Work {
    String worker;
    Integer salary;

    public Work(String worker, Integer salary) {
        this.worker = worker;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Work{" +
                "worker='" + worker + '\'' +
                ", salary=" + salary +
                '}';
    }
}
