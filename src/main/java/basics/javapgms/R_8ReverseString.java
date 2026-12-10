package basics.javapgms;

/**
 * Reverse a string by walking it backwards and printing each character.
 */
public class R_8ReverseString {

    public static void main(String[] args) {

        String str="Sumit";

        for(int i=str.length()-1;i>=0;i--){
            System.out.print(str.charAt(i));//timuS
        }
    }
}
