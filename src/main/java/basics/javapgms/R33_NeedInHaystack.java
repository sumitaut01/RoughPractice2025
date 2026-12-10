package basics.javapgms;

/*

28. Find the Index of the First Occurrence in a String
Solved
Easy
Topics
premium lock icon
Companies
Given two strings needle and haystack, return the index of the first occurrence of needle in haystack, or -1 if needle is not part of haystack.

Example 1:

Input: haystack = "sadbutsad", needle = "sad"
Output: 0
Explanation: "sad" occurs at index 0 and 6.
The first occurrence is at index 0, so we return 0.
Example 2:

Input: haystack = "leetcode", needle = "leeto"
Output: -1
Explanation: "leeto" did not occur in "leetcode", so we return -1.
 */
/**
 * First occurrence of a needle in a haystack (LeetCode 28).
 *
 * <p>NOTE: this hand-rolled version is fragile - {@code substring(i, i+3)}
 * assumes the needle is exactly 3 chars and can throw
 * StringIndexOutOfBoundsException near the end. It also never prints -1 when the
 * needle is absent. {@code haystack.indexOf(needle)} is the simple correct fix.
 */
public class R33_NeedInHaystack {

    public static void main(String[] args) {
        String str1="aadbutsad";
        String str2="sad";

        for(int i=0;i<str1.length();i++){
            // Peek at the first char before doing the (fixed-length) compare.
            if(str1.substring(i,i+1).equals(str2.substring(0,1))){

               if(str1.substring(i,i+3).equals(str2)){
                   System.out.println(i);
                   return;
               }
               else{
                  i=i+3;
                }
            }
        }

    }
}
