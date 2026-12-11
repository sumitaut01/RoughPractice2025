package zzRough;

import org.apache.http.io.SessionOutputBuffer;



/**
 * Interface basics: a constant field (implicitly public static final) and an abstract
 * method, implemented by RoughImpl. Shows reading the interface constant directly and
 * invoking the method through the implementation. Run main to see the output.
 */
class RoughOOO {
    public static void main(String[] args) {

        RoughImpl rough=new RoughImpl();
        rough.checkBal();
        System.out.println("from intercae "+myInterface.mix_bal);
    }
}


//    bal from  class500
//        implemented
//    from intercae 500

 class RoughImpl implements myInterface {
    @Override
    public void checkBal() {
        System.out.println( "bal from  class" +mix_bal);
        System.out.println("implemented");

    }
}



interface  myInterface{
    // Interface constants are implicitly public static final.
    int mix_bal=500;

     void checkBal();

}
