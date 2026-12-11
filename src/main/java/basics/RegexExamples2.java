package basics;

import java.util.regex.Pattern;
import java.util.regex.Matcher;;

/**
 * A shorter regex demo: compile {@code \d+}, match it against a sentence and print only the
 * matched groups (the digit sequences). Run the main method to see the numbers extracted.
 */
public class RegexExamples2 {

	int count = 0;
	
	static int Count=0;
	

	public static void main(String[] args) {
	Pattern p = Pattern.compile("\\d+");
		Matcher m = p.matcher("This is 123 and request is 3434. Test 123");
		Matcher m2 = p.matcher("This is 123 and request is 3434. Test 123");
		while (m.find()) {
		System.out.println(m.group());
		
	}	
		
	}	
	
}
