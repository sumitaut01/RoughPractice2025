package karat;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Moves "on hold" project names to the END of an array while keeping active projects in
 * their original order (same idea as R1_RearrangeArray). Its main method instead explores
 * null/empty/blank string checks with {@code Objects} and {@code String}.
 */
public class R3_OnHoldPRojects {

    /*
    Plain Text

project names = ["Athena", "Zeus", "Odyssey", "Zeus", "Phoeni
"Apollo"]
project on hold = "Zeus"
Show more lines
Expected Output:
Plain Text

["Athena", "Odyssey", "Phoenix", "Apollo", "Zeus", "Zeus"]
     */

    public static void main(String[] args) {


        String nullString=null;

        String emptyString="";

        // Calling a method on a null reference throws NPE, so guard with Objects.isNull first
        //System.out.println(nullString.isEmpty());//exception
        System.out.println(Objects.isNull(nullString));
        System.out.println(emptyString.isEmpty());//true
        System.out.println(emptyString.isBlank());//true (blank also covers whitespace-only strings)



    }






    public static void moveOnHoldProjects(String[] projects, String onHoldProjects) {
        // Bail out early on null/empty input instead of doing any work
        if (Objects.isNull(projects) || Objects.isNull(onHoldProjects) || onHoldProjects.isEmpty() || projects.length == 0) {
            return;
        }

        // Separate projects into active and on-hold buckets (order preserved within each)
        List<String> lstActive = new ArrayList<>();
        List<String> lstOnhold = new ArrayList<>();

        for (String s : projects) {
            if (!String.valueOf(s).equals(onHoldProjects)) { // valueOf guards against null items
                lstActive.add(s);
            } else {
                lstOnhold.add(s);
            }
        }

        // Write active projects back first, then the on-hold ones at the end
        int index = 0;
        for (String s : lstActive) {
            projects[index++] = s;
        }

        for (String s : lstOnhold) {
            projects[index++] = s;
        }




    }
}
