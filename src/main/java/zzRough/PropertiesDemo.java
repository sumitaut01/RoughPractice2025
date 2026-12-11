package zzRough;

import org.testng.annotations.Test;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Demonstrates loading key/value settings from a .properties file with
 * {@link java.util.Properties}, and resolving an enum constant by name via
 * {@code week.valueOf(...)}. No main method - run the two methods through TestNG.
 */
public class PropertiesDemo {


    @Test
    public void properties() throws IOException {
        Properties properties=new Properties();
        FileInputStream fileInputStream=new FileInputStream(new File("src/test/resources/sample.properties"));
        properties.load(fileInputStream);
        System.out.println(properties.getProperty("env"));
        System.out.println(properties.setProperty("env","qa"));
        System.out.println(properties.setProperty("newprop","newpropvalue"));
        System.out.println(properties);

    }

    @Test
    public void enumsDemo() throws IOException {
       String dd="FIRST";
        week wk=week.valueOf(dd);
        System.out.println(wk.toString());
    }
}

enum week{
   FIRST,
    SECOND;
}