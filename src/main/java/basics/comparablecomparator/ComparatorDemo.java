package basics.comparablecomparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

//we have created separate compator classes below
//with lambdas we can create in one line and muultiple in same class as compator is functional interface

//*** remeber  Comparator is functional interface hence lambda like creation possible
/**
 * {@link Comparator} three ways: standalone comparator classes ({@link AgeComparaor},
 * {@link NameComparaor}), inline lambdas, and the fluent
 * {@code Comparator.comparingInt/comparing} builders. Comparator is a functional
 * interface, so lambdas work; {@code thenComparing} chains a tie-breaker.
 */
public class ComparatorDemo {

    public static void main(String[] args) {

        List<StudentDemo> st=new ArrayList<>();
        st.add(new StudentDemo(12,"Sumit"));
        st.add(new StudentDemo(5,"Amit"));
        st.add(new StudentDemo(11,"Neha"));

        System.out.println(st);//[Student{age=12, name='Sumit'}, Student{age=5, name='Amit'}, Student{age=11, name='Neha'}]

        Collections.sort(st,new AgeComparaor());
        System.out.println(st);//[Student{age=5, name='Amit'}, Student{age=11, name='Neha'}, Student{age=12, name='Sumit'}]

        Collections.sort(st,new NameComparaor());
        System.out.println(st);//[Student{age=5, name='Amit'}, Student{age=11, name='Neha'}, Student{age=12, name='Sumit'}]

        //Comparator by Lambda
        Comparator<StudentDemo> byAgeSort = (s1, s2) ->  Integer.compare(s1.age,s2.age);
        Comparator<StudentDemo> byNameSort = (s1, s2) -> s1.name.compareTo(s2.name);

        //Other way
        Comparator<StudentDemo> byAgeSort2 = Comparator.comparingInt(s -> s.age);
        Comparator<StudentDemo> byNameSort2 = Comparator.comparing(s -> s.name);

        List<StudentDemo> stx = st.stream()
                .sorted(byAgeSort.thenComparing(byNameSort))
                .collect(Collectors.toList());

        System.out.println(stx);

    }
}

class StudentDemo  {
    int age;
    String name;

    StudentDemo(int age, String name) {
        this.age = age;
        this.name = name;
    }
}

//separate class
class AgeComparaor implements Comparator<StudentDemo>{
    @Override
    public int compare(StudentDemo o1, StudentDemo o2) {
        // return o1.age.compareTo(o2.age);//wont work with int
        return  Integer.compare(o1.age,o2.age);
    }
}

class NameComparaor implements Comparator<StudentDemo>{
    @Override
    public int compare(StudentDemo o1, StudentDemo o2) {
        return o1.name.compareTo(o2.name);
    }
}
