package basics.constructor;

/**
 * Constructor gotcha: declaring any constructor (here the {@code (int age)} one) removes
 * the compiler-provided no-arg constructor, so {@code new R1_Tricky()} would be a compile
 * error (the commented line). Add an explicit no-arg constructor if you need both.
 */
public class R1_Tricky {
    int age;
 //if we have params constructor, then default constructor is not provided while object creation

//    R1_Tricky(){
//        this.age=20;
//        System.out.println("Inside Default Constructor");
//    }
    R1_Tricky(int age){
        this.age=age;
        System.out.println("Inside Params Constructor");
    }
    public static void main(String[] args) {
       // R1_Tricky r1=new R1_Tricky();  // this will compile error as it will say matching constructor missing
    }
}
