package basics.stringbuilderbuffer;

import org.testng.annotations.Test;

/**
 * StringBuilder practice, including a credit-card masking exercise
 * ("1234567812345678" -&gt; "****_****_****_5678"): keep the last four digits, mask the rest,
 * and insert a separator every four characters. Three variants (CreditCardProb,
 * CreditCardProb_GPT, RougCard) show progressively cleaner logic; demo() contrasts String
 * immutability with StringBuffer mutability.
 */
public class Rough {

    public static void main(String[] args) {

        StringBuilder sb = new StringBuilder();
        sb.append("s");
        sb.insert(0, "x");
        System.out.println(sb);//xs
        System.out.println(sb.delete(0, 1));//s
        System.out.println(sb.delete(0, 1)); //blank

    }

    @Test
    public void CreditCardProb() {

        String num = "1234567812345678";

        StringBuilder res = new StringBuilder();

        //0 15
        //o/p   ****_****_****_5678
        for (int i = 0; i < num.length(); i++) {

            if (i > 11) {
                res.append(num.charAt(i));
            } else {
                res.append("*");
            }
            if (i < 12 && (i + 1) % 4 == 0) {
                res.append("_");
            }
        }

        System.out.println(res);
    }

    @Test
    public void CreditCardProb_GPT() {

        String num = "1234567812345678";
        StringBuilder res = new StringBuilder();

        for (int i = 0; i < num.length(); i++) {

            if (i >= num.length() - 4) {
                res.append(num.charAt(i));
            } else {
                res.append("*");
            }

            if (i < num.length() - 4 && (i + 1) % 4 == 0) {
                res.append("_");
            }
        }

        System.out.println(res);
    }

    @Test
    public void demo(){
     String name="sumit";
     System.out.println(name);//sumit
        System.out.println(name+"xx");//sumitxx
        System.out.println(name);//sumit

        StringBuffer sb=new StringBuffer(name);
        sb.append("Y");
        System.out.println(sb);//sumitY

       //sb.deleteCharAt(10);
       // System.out.println(sb);//java.lang.StringIndexOutOfBoundsException: Index 10 out of bounds for length 6
    }

    @Test
    public void RougCard(){
        String num = "1234567812345678";

        StringBuffer sb=new StringBuffer();
        for(int i=0;i<num.length();i++){

            if(i<=11){
                sb.append("*");
                if((i+1)%4==0){
                     sb.append("-");
                }
            }
            else{
                sb.append(num.charAt(i));
            }
        }

        System.out.println(sb);

    }
}
