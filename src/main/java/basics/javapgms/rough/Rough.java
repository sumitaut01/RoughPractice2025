package basics.javapgms.rough;

import org.apache.http.io.SessionOutputBuffer;
import org.testng.annotations.DataProvider;
import org.testng.annotations.ObjectFactory;
import org.testng.annotations.Test;

import java.util.*;

/**
 * Big mixed practice class of common coding-round questions: two-sum, char counts,
 * last non-repeating char, second largest, ordering with a Comparator, number/array
 * reverse, factorial (recursive), string immutability, duplicate removal, TestNG
 * {@code @DataProvider}, array de-duplication, 0/1 segregation and card masking.
 *
 * <p>Tests are independent and append their expected output in comments. Known
 * BUGS documented inline:
 * <ul>
 *   <li>{@link #twoSum()} looks up {@code eSum - i} (the index) instead of
 *       {@code eSum - arr[i]} (the value).</li>
 *   <li>{@link #Move0and1()} / {@link #segregate()} are fine, but
 *       {@link #DuplicatesInarray()} prints each duplicate multiple times.</li>
 *   <li>{@code dup} comments on {@link #ustccmaskingtryaagain()} show the
 *       dash-insertion offset is off by one.</li>
 * </ul>
 */
public class Rough {

    @Test
    public void twoSum() {

        int arr[] = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};

        int eSum = 9;

        HashMap<Integer, Integer> hm = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {

            int lookup = eSum - i; // BUG: should be eSum - arr[i] (value, not index)

            if (hm.containsKey(lookup)) {
                System.out.println(i + " " + lookup);
            } else {
                hm.put(arr[i], i);
            }
        }
    }
    //5 4
    //6 3
    //7 2
    //8 1
    //9 0

    @Test
    public void charCount() {
        String str = "this is is";
        HashMap<Character, Integer> hm = new HashMap<>();
        for (char c : str.toCharArray()) {
            if (!hm.containsKey(c)) {

                hm.put(c, 1);
            } else {
                hm.put(c, hm.get(c) + 1);
            }
        }
        System.out.println(hm);//{ =2, s=3, t=1, h=1, i=3}
    }

    @Test
    public void charCountArray() {
        String str = "this is is";

        int[] data = new int[256];

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            data[(int) ch]++;
        }

        System.out.println(Arrays.toString(data));

        for (int i = 0; i < data.length; i++) {
            if (data[i] > 0) {
                System.out.println(i + " " + data[i] + " " + (char) i);
            }
        }

    }

    @Test
    public void lastNonRepeatingChar() {
        String str = "this is is";
        HashMap<Character, Integer> hm = new LinkedHashMap<>();
        for (char c : str.toCharArray()) {
            if (!hm.containsKey(c)) {

                hm.put(c, 1);
            } else {
                hm.put(c, hm.get(c) + 1);
            }
        }

        for (int i = str.length() - 1; i >= 0; i--) {
            char ch = str.charAt(i);
            if (hm.get(ch) == 1) {
                System.out.println(ch + " " + hm.get(ch));//h 1
                break;
            }
        }
    }

    @Test
    public void Arran2nnd() {
        int arr[] = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};

        int first = arr[0], second = arr[0];

        for (int i : arr) {

            if (i > first) {

                second = first;
                first = i;
            } else {
                if (i > second) {
                    second = i;
                }
            }
        }

        System.out.println(first);//9
        System.out.println(second);//8
    }

    @Test
    public void ordering_Thisisit() {
        String str = "this is india";

        TreeSet<String> ts = new TreeSet<>(new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                // return o1.length()-o2.length(); //[is, this, india]

                return -(o1.length() - o2.length()); //[india, this, is]
            }
        });

        for (String s : str.split(" ")) {
            ts.add(s);
        }

        System.out.println(ts);

    }

    @Test
    public void ReverseNum() {
        int num = 12345;
        int rev = 0;

        System.out.println(num);
        while (num > 0) {
            rev = rev * 10 + num % 10;
            num = num / 10;
        }
        System.out.println(rev);

        //        12345
//        54321

    }

    @Test
    public void Move0and1() {

        int arr[] = {1, 0, 1, 0, 0, 1};
        int j = 0;
        System.out.println(Arrays.toString(arr));
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == 0) {
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
                j++;
            }
        }

        System.out.println(Arrays.toString(arr));
        //[1, 0, 1, 0, 0, 1]
        //[0, 0, 0, 1, 1, 1]

    }

    @Test
    public void factorial() {
        System.out.print(fact(5));//120
    }

    public static int fact(int n) {

        if (n == 1) return 1;
        int fact = n * fact(n - 1);
        return fact;

    }

    @Test
    public void reverse() {

        String str = "this is sparta";
        String rev = "";

        System.out.println(str);
        for (int i = str.length() - 1; i >= 0; i--) {
            rev = rev + str.charAt(i);
        }
        System.out.println(rev);
    }

    @Test
    public void reverseArrayStringOnPlace() {
        String[] str = {" this", "is", "it"};

        System.out.println(Arrays.toString(str));
        //op    siht si ti
        for (int i = 0; i < str.length; i++) {
            String s = str[i];
            String temp = "";
            for (int j = s.length() - 1; j >= 0; j--) {
                temp = temp + s.charAt(j);
            }
            str[i] = temp;
        }
        System.out.println(Arrays.toString(str));

        //[ this, is, it]
        //[siht , si, ti]
    }

    @Test
    public void maxOfSubArray() {

    }

    @Test
    public void longestCommonPrefix() {

    }

    @Test
    public void coforge() {
        String str = "aabbccadd";
        ////a2b2c2a1d2
        int count = 0;
        int i = 0;
        while (i < str.length()) {
            count = 0;
            for (int j = i; j < str.length(); j++) {
                if (str.charAt(i) == str.charAt(j)) {
                    count++;
                } else {

                    break;
                }
            }
            System.out.println(str.charAt(i) + "" + count);
            i = i + count;

        }
    }

    //failing
    @Test
    public void ustccmaskingtryaagin() {
        String card = "1234567890123456";

        StringBuffer sb = new StringBuffer();

        for (int i = 0; i < card.length(); i++) {
            if (i >= 12) {
                sb.append(card.charAt(i));
            } else {
                sb.append("*");
            }
        }

        System.out.println(sb);
        for (int i = 0; i < sb.length() - 1; i++) {
            if ((i + 1) % 4 == 0) {
                sb.insert(i + 1, "-");
            }
        }

        System.out.println(sb);

    }

    @Test(dataProvider = "mine")
    public void dataRun(String un, String password) {
        System.out.println(un + " " + password);
        //Sumit Sumtpws
        //Amit AmitPwd
    }

    @DataProvider(name = "mine")
    public Object[][] myprovider() {
        Object[][] data = new Object[2][2];
        data[0][0] = "Sumit";
        data[0][1] = "Sumtpws";
        data[1][0] = "Amit";
        data[1][1] = "AmitPwd";
        return data;
    }

//    @DataProvider (name = "mineIterator")
//    public Iterator<Object> myprovider2() {
//        Object[][] data = new Object[2][2];
//        data[0][0] = "Sumit";
//        data[0][1] = "Sumtpws";
//        data[1][0] = "Amit";
//        data[1][1] = "AmitPwd";
//
//        data.
//    }

    @Test
    public void StringImmutable() {

        String s1 = "sumit"; //scp
        String s2 = "sumit";//scp  s1,s2 point to same

        String s3 = new String("Sumit");// heap

        System.out.println(System.identityHashCode(s1));
        System.out.println(System.identityHashCode(s2));
        System.out.println(System.identityHashCode(s3));

    }

    // extra

    @Test
    public void rev() {

        String str = "sumit";
        String rev = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            rev = rev + str.charAt(i);
        }
        System.out.println(rev);//timus
    }

    @Test
    public void firsNonRepeated() {
        String str = "software services";

        LinkedHashMap<Character, Integer> lhm = new LinkedHashMap<>();
        for (Character c : str.toCharArray()) {
            lhm.put(c, lhm.getOrDefault(c, 0) + 1);
        }
        System.out.println(lhm);

        for (Map.Entry<Character, Integer> es : lhm.entrySet()) {

            if (es.getValue() == 1) {
                System.out.println(es.getKey() + " " + es.getValue());
                break;
            }
        }

        //{s=3, o=1, f=1, t=1, w=1, a=1, r=2, e=3,  =1, v=1, i=1, c=1}
        //o 1

    }

    @Test
    public void RemoveDuplicates() {

        String str = "banaans";
        // bans

        String woDups = "";

        for (char c : str.toCharArray()) {

            if (woDups.indexOf(c) == -1) {
                woDups = woDups + c;
            }
        }

        System.out.println(woDups);//bans
    }

    @Test
    public void charCountAgain() {
        String str = "this is is";
        HashMap<Character, Integer> hm = new HashMap<>();
        for (Character c : str.toCharArray()) {
            hm.put(c,hm.getOrDefault(c,0)+1);
        }
        System.out.println(hm);//{ =2, s=3, t=1, h=1, i=3}
        hm.forEach((k,v)->System.out.println(k+"=>"+v));
        // =>2
        //s=>3
        //t=>1
        //h=>1
        //i=>3
    }

    @Test
    public  void TwoSumRough(){

     int arr[]={0,1,2,3,4,6,7,8,9};
     int eSum=9;

     HashMap<Integer,Integer> hm=new HashMap<>();

     for(int i=0;i<arr.length;i++){
         int num=eSum-arr[i];
         if(hm.containsKey(num)){
             System.out.println(arr[i] + " " +num);
         }
         else{
             hm.put(arr[i],i);
         }
     }
    }

    @Test
    public void DuplicatesInarray(){

       int arr[]={1,2,3,2,4,6,6,1};
       // via double loop
        for(int i=0;i<arr.length;i++){
            for(int j=0;j< arr.length;j++){
                if(i==j)continue;;
                if(arr[i]==arr[j]){
                    System.out.println(arr[i]);
                }
            }
        }

    }

    @Test
    public void segregate(){

        int arr[]={0,1,0,1,0,0,1,1};
        int j=0;
        System.out.println(Arrays.toString(arr));
        for (int i=0;i<arr.length;i++){

          if(arr[i]==0){
              int temp=arr[i];
                      arr[i]=arr[j];
                      arr[j]=temp;
              j++;
          }
        }
        System.out.println(Arrays.toString(arr));

    }

}
