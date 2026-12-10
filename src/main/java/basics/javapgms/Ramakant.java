package basics.javapgms;//Eg Input - Ramakant
//output - R1a1m1a1k1a2n1t1
// R1a1m1a2k1a3n1t1

/**
 * Print "Ramakant" with the running count per character using substring/replace
 * counting: R1a1m1a2k1a3n1t1.
 *
 * <p>For each index i it counts how many times ch[i] appears in name[0..i) by
 * comparing the length before and after removing that char. This is O(n^2) and
 * harder to read than a simple HashMap counter ({@code R_38Ramakant}).
 */
public class Ramakant {

	public static void main(String[] args) {

		String name = "Ramakant";
		String text = "";
		for (int i = 0; i < name.length(); i++) {
			char[] ch = name.toCharArray();
			// (length before) - (length after removing ch[i]) = earlier occurrences.
			text = text + ch[i] + ((name.substring(0, i).length()) - (name.substring(0, i).replace(String.valueOf(ch[i]),"").length())+1);
		}
		System.out.println(text);
	}
}
