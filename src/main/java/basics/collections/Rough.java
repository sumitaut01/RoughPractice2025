package basics.collections;

//just rough work

import org.testng.annotations.Test;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Scratchpad for the core collection types and how to loop/sort them: List,
 * HashMap, HashSet, Comparator/Comparable, ArrayList duplicate removal, LinkedList,
 * and TreeMap.
 *
 * <p>BUGS in {@link #ArrayListDemo()}: {@code hs.add} is called for both branches
 * (the inner add always returns false), and removing by index inside a for-loop
 * skips the element that shifts into the removed slot. Prefer
 * {@code list.removeIf(...)} or iterate a copy.
 *
 * <p>In {@link #List()} printing {@code stream().sorted(...)} without a terminal
 * operation prints the stream object, not the data - add {@code .collect(...)}.
 */
public class Rough {

    @Test
    public void List() {
        List<String> lstr = new ArrayList<>();
        lstr.add("sumit");
        lstr.add("neha");
        lstr.add("raj");

        //1
        for (String s : lstr) {
            System.out.println(s);
        }

        //2
        lstr.forEach(s -> System.out.println(s));
        //sumit
        //neha
        //raj

        //3
        System.out.println("reverse sorting");
        System.out.println(lstr.stream().sorted(Collections.reverseOrder()));// java.util.stream.SortedOps$OfRef@5fdef03a
        System.out.println(lstr.stream().sorted(Collections.reverseOrder()).collect(Collectors.toList()));//[sumit, raj, neha]

        //4
        System.out.println("normal sorting");
        Collections.sort(lstr);
        System.out.println(lstr);//[neha, raj, sumit]

        //5

    }

    @Test
    public void HashMapDemo() {

        Map<String, String> hm = new HashMap<>();
        hm.put("Name", "Sumit");
        hm.put("Branch", "IT");
        hm.put("Year", "2004");

        //1
        System.out.println("Normal sout");
        System.out.println(hm);

        //2
        System.out.println("viafor each");
        hm.keySet().stream().forEach(k -> System.out.println(k + "===>" + hm.get(k)));

        //3
        System.out.println("via entry set");
        for (Map.Entry<String, String> s : hm.entrySet()) {

            System.out.println(s.getKey());
            System.out.println(s.getValue());
        }

    }

    @Test
    public void SetDemo() {

        System.out.println("via for ss");
        Set<String> ss = new HashSet<>();
        ss.add("Sumit");
        ss.add("Amit");
        ss.add("Neha");

        //1
        System.out.println(ss);//[Neha, Amit, Sumit]

        //2
        System.out.println("via for each");
        for (String s : ss) {
            System.out.println(s);
        }

        //3 via stream
        ss.stream().forEach(s -> System.out.println(s));

        //4
        //sort
        System.out.println(ss.stream().sorted().collect(Collectors.toList()));

    }

    @Test
    public void ComparatorDemo(){
        Comparator<Data> dName= (a,b)-> a.name.compareTo(b.name);
        Data[] arr={new Data(222,"Zagar"),new Data(20,"Asmit")};
        System.out.println(Arrays.toString(arr));
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));

        Arrays.sort(arr,dName);
        System.out.println(Arrays.toString(arr));//[Data:value20 data:nameAsmit, Data:value10 data:nameZagar]

     //[value222 nameZagar, value20 nameAsmit] //as inserted
        //[value20 nameAsmit, value222 nameZagar]  //value sorting natural
        //[value20 nameAsmit, value222 nameZagar] // name sorting s in comparator
    }

    @Test
    public void ArrayListDemo(){

        ArrayList<String> st=new ArrayList<>();
        st.add("sumit");
        st.add("neha");
        st.add("amit");
        st.add("sumit");

        //remove duplicates
        System.out.println("before removing");
        System.out.println(st);
        HashSet<String> hs=new HashSet<>();
        for(int i=0;i<st.size();i++) {
            // BUG: the inner add is redundant, and remove(i) shifts later elements.
            if (hs.add(st.get(i))) {
                hs.add(st.get(i));
            } else {
                st.remove(i);
            }
        }
        System.out.println("after  removing");
        System.out.println(st);

        st.forEach(s-> System.out.println(s));
        System.out.println("Iterating------");
        Iterator<String> it=st.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }
    }

    @Test
    public void LinkedList(){

        List<String> str=new LinkedList<>();
        str.addLast("Last");
        str.add("sumit");
        str.add("sumit");
        str.add("Amit");
        str.addFirst("First");
        System.out.println(str);

    }

    @Test
    public void TreeMapDemo(){

        System.out.println();
        TreeMap<String,String> tm=new TreeMap<>();
        tm.put("name", "Sumit");
        tm.put("lastname", "Raut");
        tm.put("zone", "north");
        System.out.println(tm);

     //   Comparable<String> cc= ((a,b)-> Integer.compare(a);

    }

    @Test
    public void Rough(){

        List<String> lst=new ArrayList<>();
        System.out.println(lst);
        lst.add("Sumit");
        lst.add("Neha");
        lst.add("Amit");
        System.out.println(lst);//[Sumit, Neha, Amit]
        Collections.sort(lst);
        System.out.println(lst);//[Amit, Neha, Sumit]

        Collections.reverse(lst);
        System.out.println(lst);//[Sumit, Neha, Amit]

        //
        List<String> lstfirst=new ArrayList<>();
        lstfirst.add("Sumit");
        lstfirst.add("Neha");

        List<String> lstsecond=new ArrayList<>();
        lstsecond.add("AMit");
        lstsecond.add("Neha");

        List<String> lstthird=new ArrayList<>();
        lstthird.add("Neha");
        lstthird.add("Sumit");

        List<String> lstfour=new ArrayList<>();
        lstfour.add("Sumit");
        lstfour.add("Neha");

        System.out.println(Objects.equals(lstfirst, lstsecond));

        System.out.println(Objects.equals(lstfirst, lstthird));
        System.out.println(Objects.equals(lstfirst, lstfour));

    }

}

/** Helper value/name POJO with a natural order by {@code value}; used in {@code ComparatorDemo()}. */
class Data implements Comparable<Data> {
    int value;
    String name;

    public Data(int value,String name){
        this.value=value;
        this.name=name;
    }
    @Override
    public String toString() {
        return "value" + value + " name" + name;
    }
    @Override
    public int compareTo(Data o) {
        return (this.value-o.value);
    }
}
