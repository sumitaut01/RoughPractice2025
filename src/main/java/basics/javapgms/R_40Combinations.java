package basics.javapgms;

/*

abc
ab
ac
a
bc
b
c

 */
/**
 * Print every subsequence (combination) of a string using recursion.
 *
 * <p>Each character is either included or excluded, giving 2^n results.
 * NOTE: the empty subsequence is printed first because the recursion reaches
 * the base case before adding any character.
 */
public class R_40Combinations {

        public static void main(String[] args) {
            String s = "abc";
            subsequence(s, "");
        }

        static void subsequence(String str, String ans) {
            if (str.length() == 0) {
                System.out.println(ans);
                return;
            }

            char ch = str.charAt(0);
            String remaining = str.substring(1);

            // 1. Include current character
            subsequence(remaining, ans + ch);

            // 2. Exclude current character
            subsequence(remaining, ans);
        }

    }
