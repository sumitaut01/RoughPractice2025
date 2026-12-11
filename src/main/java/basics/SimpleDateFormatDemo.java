package basics;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Date formatting and parsing with {@link java.text.SimpleDateFormat}. The pattern string
 * controls both directions: {@code format(Date)} turns a Date into text, and
 * {@code parse(String)} turns text into a Date (throwing ParseException on mismatch). Run
 * main to see the formatted and parsed dates.
 */
public class SimpleDateFormatDemo {
		  public static void main(String args[]) throws ParseException 
	  { 
	    // Formatting as per given pattern in the argument 
	    SimpleDateFormat ft = new SimpleDateFormat("dd-MM-yyyy"); 
	    String str = ft.format(new Date()); // Date -> String using the pattern
	    System.out.println("Formatted Date : " + str); //Formatted Date : 25-08-2026
	  
	    // parsing a given String 
	    str = "02/18/1995"; 
	    ft = new SimpleDateFormat("MM/dd/yyyy"); 
	    Date date = ft.parse(str); // String -> Date, must match the pattern or ParseException
	  
	    // this will print the date as per parsed string 
	    System.out.println("Parsed Date : " + date); 
	  } 
	} 


