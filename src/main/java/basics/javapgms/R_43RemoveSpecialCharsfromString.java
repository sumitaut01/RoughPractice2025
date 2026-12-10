package basics.javapgms;

/**
 * Remove every character that is not a letter, digit or space using a regex.
 * The {@code ^} inside the character class negates it.
 */
public class R_43RemoveSpecialCharsfromString {

	public static void main(String[] args) {

		String demo="sumit%%%$$##@@&&raut";
		System.out.println(demo.replaceAll("[^a-z A-Z 0-9]",""));
		//sumitraut

	}

}
