package basics;

/**
 * Overriding {@code toString()}: {@code Something} returns a readable
 * {@code "values from class Something ..."} instead of the default
 * {@code ClassName@hashcode}. Run the main method to see the custom string.
 */
public class RX_toString {

    public static void main(String[] args) {

        Something something=new Something(12,"Sumit");
        System.out.println(something.toString()); // calls the overridden toString below
    }
}

    class Something{
        int someval1;
        String someStringval2;

        public Something(int someval1, String someStringval2) {
            this.someval1 = someval1;
            this.someStringval2 = someStringval2;
        }

        @Override
        public String toString(){ // override gives a human-readable representation
            return "values from class Something "+ someval1 +" "+someStringval2;
        }


    }

