package karat;

/**
 * Reverses a string using {@code StringBuffer.reverse()}. Run main to print "timuS", the
 * reverse of "Sumit".
 */
public class R6_ReverseStringStringBuilder {

    public static void main(String[] args) {
        String s = "Sumit";
        // Wrap the string, reverse it in place, and read the result back
        StringBuffer sb = new StringBuffer(s).reverse();
        System.out.println(sb);
    }
}
