package basics.javapgms;

import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.HashSet;

/**
 * Print the duplicate words of a sentence.
 *
 * <p>{@link HashSet#add} returns false when the word is already present, so the
 * condition doubles as the duplicate check. O(n) time.
 */
public class R27_DuplicateWordsInString {

    public static void main(String[] args) {

        String st="this will have java selenium java selenium";

        String[] aSt=st.split(" ");

        HashSet<String> hs =new HashSet<String>();

        for(String s:aSt){
            // add() == false means the word was already in the set.
            if(!hs.add(s)){
                System.out.println(s);
            }
        }

        //java
        //selenium

    }

    @Test
    public void Rough(){
        // Alternative check using StringBuffer.indexOf. NOTE: words are appended
        // with no separator, so a word can "match" across two shorter words.
        String st="this will have java selenium java selenium";

        StringBuffer sb=new StringBuffer();

          for(String s: st.split(" "))
            if(sb.indexOf(s)!=-1){
                System.out.println(s);
            }
          else{
              sb.append(s);
            }
        }

        //java
    //selenium
    }
