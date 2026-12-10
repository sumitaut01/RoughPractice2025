package basics.javapgms;

//abcabcbb
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

//The length of the longest substring without repeating characters is
/**
 * Longest substring without repeating characters (sliding window).
 *
 * <p>{@link #lengthOfLongestSubString(String)} is the clean solution: expand the
 * window with {@code end}, move {@code start} past the previous occurrence of a
 * repeated character. The other methods are practice/brute-force variants.
 */
public class R31_LongestSubString {

    /**
     * Sliding-window solution. Runs in O(n): each index is visited at most once.
     */
    public static int lengthOfLongestSubString(String str) {
        int start = 0;
        int maxLength = 0;
        Map<Character, Integer> charMap = new HashMap<>();

        // The 'end' pointer moves to expand the window.
        for (int end = 0; end < str.length(); end++) {
            char currentChar = str.charAt(end);

            // If the character is already in the map and its last seen index
            // is within the current window (i.e., >= start).
            if (charMap.containsKey(currentChar) && charMap.get(currentChar) >= start) {
                // The 'start' pointer moves to the right, to the position after the last
                // occurrence of the repeating character.
                start = charMap.get(currentChar) + 1;
            }

            // Update the map with the current character's index.
            charMap.put(currentChar, end);

            // Calculate the length of the current window and update maxLength.
            maxLength = Math.max(maxLength, end - start + 1);
        }

        return maxLength;
    }

    public static void main(String[] args) {
        String input = "abcagcd";
        int ml = lengthOfLongestSubString(input);
        System.out.println("The length of the longest substring without repeating characters is: " + ml);

        // Second attempt below is incomplete: it clears the map each round and
        // never prints max, so it is only here for comparison.
        int s=0,e=0,max=0,curr=0;

        HashMap< Character,Integer> hm=new HashMap<>();
        while(s<input.length() && e<input.length()){
            if(!hm.containsKey(input.charAt(e))){
                hm.put(input.charAt(e),1);
            }
            curr=hm.size();
            max=Math.max(curr, max);
            s++;
            e=s;
            hm.clear();
        }
    }

    /** Brute-force version: try every starting index and stop at the first repeat. */
    @Test
    public void Rough(){
       //brute
        int start = 0;
        int maxLength = 0;
        String input = "abcfhagcd";
        int max=0;

        HashSet<Character> hs;
        for(int i=0;i<input.length();i++){
            hs=new HashSet<>();

            for (int j=i;j<input.length();j++){

                if(hs.add(input.charAt(j))) {
                    max=Math.max(max, hs.size());
                }
                else{
                   break;
                }
            }
        }

        System.out.println(max);
    }

    /** Incomplete practice attempt - kept for reference (composes a string but never uses it). */
    @Test
    public void Rough2(){
        String input = "abcagcd";

        for(int i=0;i<input.length();i++){
            int max=0;
            String res="";
            for(int j=i;j<input.length();j++){
                if(input.charAt(i)!=input.charAt(j)){
                    res=res+input.charAt(j);
                    max++;
                }
            }

        }
    }
}
