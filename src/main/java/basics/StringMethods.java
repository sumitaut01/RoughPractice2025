package basics;

import io.restassured.response.Response;

import java.util.Arrays;

import static io.restassured.RestAssured.given;

/**
 * A tour of common {@code String} methods and the String Constant Pool (SCP). Covers
 * hashCode vs identityHashCode, {@code ==} vs {@code equals}, matches, charAt/indexOf,
 * toCharArray, replace/split/substring, compareTo, and {@code String.format} placeholders.
 * Run main to see each result.
 */
public class StringMethods {

    public static void main(String[] args) {
        String s1="Sumit";//SCP - literal lives in the String Constant Pool
        String s2="Sumit";//no new string in SCP.  s2 just points to the same pool entry as s1
        String s3=new String("Sumit");//heap memory - forces a separate object on the heap
        /*

hashCode()
For String, it’s content-based.
All strings with the same sequence of characters have the same hashCode(),
regardless of whether they live in SCP or heap.
         */

        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());
        System.out.println(s3.hashCode());
        //80245910
        //80245910
        //80245910

        //Notice, we have used  identityHashCode , which is memory based (not content-based like hashCode)

        System.out.println(System.identityHashCode(s1));
        System.out.println(System.identityHashCode(s2));
        System.out.println(System.identityHashCode(s3));
        //2104457164
        //2104457164
        //1521118594  --- different for s3

        //Equals and == (== compares references; equals compares content)
        System.out.println(s1==s2);//true - same pool reference
        System.out.println(s1==s3);//false - s3 is a different heap object
        System.out.println(s1.equals(s2));//true
        System.out.println(s1.equals(s3));//true

        System.out.println("Separator");
        System.out.println(s1.matches("^Su"));//false... matches() requires the WHOLE string to match, not a partial
        System.out.println(s1.matches("^Su.*"));//true... looking for fulll match
        System.out.println(s1.matches(".*it"));//true
        System.out.println(s1.matches("//d+"));//false

        String sNum="123";
        System.out.println(sNum.matches("\\d+"));//true

        System.out.println(s1.charAt(0));//s
        //System.out.println(s1.charAt(50));//StringIndexOutOfBoundsException

        System.out.println(s1.indexOf("t"));//4
        System.out.println(s1.indexOf("x"));//-1


        //
        for(char ch: s1.toCharArray()){
            System.out.println(ch);
        }
//        S
//                u
//        m
//                i
//        t


        System.out.println(s1.length());//5
        System.out.println(s1.replace("S","X"));//Xumit
        System.out.println(Arrays.toString((s1.split(""))));//[S, u, m, i, t]

        System.out.println(s1.substring(1));//umit

        System.out.println(s1.substring(0,1));//S

        System.out.println(s1.concat("XX"));//SumitXX

        System.out.println(s1.startsWith("S"));//true
        System.out.println(s1.endsWith("S"));//false


        System.out.println(s1.contentEquals(new StringBuffer("sagar")));//false


        String a1="Apple";
        String a2="Banana";

        //Lexographic comparison
        //A is 65 B is 66  65-66 is negative
        System.out.println(a1.compareTo(a2));//-1 - returns negative/zero/positive for less/equal/greater

        System.out.println(a2.compareTo(a1));//1

        System.out.println(a1.compareTo("Apple"));//0


        String test="raftaar";
        System.out.println(test.replace("r", "X"));//XaftaaX


        String test2="XaftaaX";
        System.out.println(test2.replaceFirst("X", "r"));//raftaaX


        String test3="#12XaftaaX66%^";
        System.out.println(test3.replaceAll("[a-z A-z]", ""));//#1266% - removes letters, keeps digits/symbols




        //Way of creation:
        String x1="Sumit";
        String x2=new String("Sumit");
        String x3=new StringBuffer("First").append("Second").toString();

        char []ax4={'a','b','c','d'};
        String x4= new String(ax4);



        //format - %s is a String placeholder

        String result = String.format("Hello %s", "Sumit");

        System.out.println(result); //Hello Sumit


        String name = "Sumit";
        int age = 39;
        String msg = String.format("Name = %s Age = %d", name, age);

        System.out.println(msg);//Name = Sumit Age = 39


        /*
        Common placeholders
Placeholder	Type
%s	String
%d	Integer
%f	Floating point
%b	Boolean
%c	Character
%n	New line
         */

        double price = 123.4567;

        System.out.println(
                String.format("%.2f", price)
        );
//123.46


        System.out.println(
                String.format("%05d", 25)
        );
        //00025



        int filmId=2;
        String endpoint =
                String.format("/films/%d", filmId); // %d placeholder for the integer id

        Response response =
                given()
                        .get(endpoint); // RestAssured GET using the built URL

    }
}
