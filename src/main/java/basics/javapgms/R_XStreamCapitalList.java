package basics.javapgms;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Stream pipeline: filter names longer than 3 chars, uppercase them, collect,
 * then print.
 *
 * <p>{@code filter -> map -> collect} is the canonical stream chain; the collect
 * is technically unnecessary here since the result is only printed.
 */
public class R_XStreamCapitalList {

    public static void main(String[] args) {

        List<String> lst=new ArrayList<>();

        lst.add("Sumit");
        lst.add("Neha");
        lst.add("Raj");

        System.out.println(lst);//[Sumit, Neha, Raj]

        // get all names with length >3 ,make them uppercase,collect to list
        // (filter keeps long names, map applies toUpperCase, then print each)
        lst.stream().filter(s->s.length()>3).map(String::toUpperCase).collect(Collectors.toList()).
                forEach(x-> System.out.println(x));
        //SUMIT
        //NEHA
    }
}
