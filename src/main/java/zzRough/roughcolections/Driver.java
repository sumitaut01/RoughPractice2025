package zzRough.roughcolections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Demo driver for {@link M1}: builds a few {@code M1} objects, puts two of them
 * into an {@link ArrayList} and prints the list (which relies on M1.toString()).
 * Run it as a Java application via its main method.
 */
public class Driver {

    public static void main(String[] args) {

        M1 m12=new M1("Sumit", 39);
        M1 m13=new M1("Neha", 36); // created but never added to the list below
        M1 m11=new M1("Amit", 42);

        List<M1> lm1=new ArrayList<>();
        lm1.add(m11);
        lm1.add(m12);
        // Prints using M1.toString(); no sort() here, so insertion order is kept.
        System.out.println(lm1);//[M1{name='Amit', age=42}, M1{name='Sumit', age=39}]

    }

}

