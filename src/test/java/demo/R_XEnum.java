package demo;

import myproject.enums.EnvEnum;
import myproject.enums.RunMode;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Read values from a properties file and convert them to enums.
 *
 * <p>{@code EnvEnum.UAT} is used directly in a switch (Java 14+ arrow case);
 * {@code RunMode.valueOf(properties.getProperty("runmode").toUpperCase())} shows the
 * string-to-enum path. NOTE: a missing or misnamed value makes valueOf throw
 * IllegalArgumentException - production code might use a lenient lookup instead.
 */
public class R_XEnum {
    public static void main(String[] args) throws IOException {

        Properties properties=new Properties();
        FileInputStream fileInputStream=new FileInputStream("src/test/resources/sample.properties");
        properties.load(fileInputStream);

        System.out.println(properties);//{runmode=local, env=uat}

        //From enum directly
        EnvEnum env= EnvEnum.UAT;
        switch (env){
            case QA, UAT -> System.out.println(env.getFullName());//User Acceptance Testing
        }
        //From Valueof
        RunMode runEnv= RunMode.valueOf(properties.getProperty("runmode").toString().toUpperCase());

    }
}
