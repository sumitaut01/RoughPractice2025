package reporters;


import org.openqa.selenium.chrome.ChromeOptions;

import java.util.ArrayList;

/**
 * Builder for {@link ChromeOptions}: returns a plain options object (no extra
 * arguments) to pass to {@code new ChromeDriver(...)}. The real configuration
 * lines are commented out, so this is mostly a placeholder.
 */
public final class ChromeOptionsList {

    public static ChromeOptions setlocalChromeOptions() {
       // ArrayList<String> localOptions = (ArrayList<String>) ConfigFactory.getConfig().localchromeoptions();
        ChromeOptions options = new ChromeOptions();
        try{
       // localOptions.forEach(opt -> options.addArguments("--" + opt.trim().trim()));
        //options.addArguments("--");
        }
        catch (Exception oEx){
            System.out.println("Error while adding creating chrome options. Returning default chrome options");
        }
        return options;
    }
}
