package basics;

/**
 * Removing special characters with {@code replaceAll}: the regex {@code [^a-z A-Z 0-9]}
 * matches everything that is NOT a letter or digit, and replaces it with an empty string.
 * Run the main method to see {@code "sumit%%%$$##@@&&raut"} become {@code "sumitraut"}.
 */
public class RemoveSpecialCharsfromString {

	public static void main(String[] args) {

		String demo="sumit%%%$$##@@&&raut";
		// ^ inside [...] negates the character class, so only non-alphanumeric chars are removed
		System.out.println(demo.replaceAll("[^a-z A-Z 0-9]",""));
		//sumitraut

	}

}
