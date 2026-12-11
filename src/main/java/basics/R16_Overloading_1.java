package basics;

/**
 * Method overloading: two {@code sum} methods differ only by parameter type (int vs
 * double). The compiler picks the matching overload at compile time from the argument
 * type, so {@code sum(12,23)} calls the int version and {@code sum(12.5,23.5)} the double.
 * Run the main method to see both messages.
 */
public class R16_Overloading_1 {

    public static void main(String[] args) {

        R16_Overloading_1 ol=new R16_Overloading_1();
        ol.sum(12,23);
        ol.sum(12.5,23.5);

    }
    public void sum(int a,int b){
        System.out.println("Integer based method called");


    }

    public void sum(double a,double b){
        System.out.println("Double based method called");
    }
}
