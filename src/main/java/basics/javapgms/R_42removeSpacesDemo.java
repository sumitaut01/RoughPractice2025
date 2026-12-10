package basics.javapgms;

/**
 * Remove all whitespace (spaces, tabs, newlines) with the regex {@code \s}.
 */
public class R_42removeSpacesDemo {

	public static void main(String[] args) {

		String text=" this   is  sparta   ";
		System.out.println(text.replaceAll("\\s", "")); //thisissparta
	}

}
