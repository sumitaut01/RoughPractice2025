package basics;

import org.testng.annotations.Test;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

/**
 * Reading a text file two ways: a {@code BufferedReader} wrapped around a
 * {@code FileReader} (line-by-line), and a {@code Scanner} over a {@code File}. Both close
 * their resources when done. Run the main method to read the demo files at the hard-coded
 * path.
 */
public class readDataFromTextfile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		System.out.println(System.getProperty("user.dir")); // H:\eclipseWin10\com.resurrectionJavaPgm.af

		FileReader file = new FileReader("H:\\eclipseWin10\\com.resurrectionJavaPgm.af\\Files\\demo.txt");
		BufferedReader br = new BufferedReader(file); // buffer reads for efficiency
		String str;
		while ((str = br.readLine()) != null) { // readLine returns null at end of file
			System.out.println(str);
		}
		br.close();
		
		
		
		
		
		
		//Method 2:
		//File+Scanner
		File f=new File("H:\\eclipseWin10\\com.resurrectionJavaPgm.af\\Files\\demo2.txt");
		Scanner sc=new Scanner(f); // Scanner can also read directly from a File
		while(sc.hasNextLine()) {
			System.out.println(sc.nextLine());
		}
		
		sc.close();
		
	}







}
