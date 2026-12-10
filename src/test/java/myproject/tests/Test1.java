package myproject.tests;


import demo.threadlocal.DriverManager;
import myproject.Reporters.ExtentLogger;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.*;
import java.time.Duration;

/**
 * Sample TestNG tests that show how the framework pieces fit together.
 *
 * <p>Only {@code googleTest} and {@code facebookTest} are listed in
 * {@code testngmyproject.xml} (the suite Surefire runs). The other methods are
 * practice examples that can be executed from the IDE.
 */
public class Test1 extends  BaseTest{
    /**
     * Basic smoke test. BaseTest has already created the driver and the report
     * entry, so this method only navigates and logs.
     */
    @Test(groups = "smoke")
    public void googleTest() {

        ExtentLogger.logInfo("Test Execution started");
        // These values come from Maven profiles in pom.xml (-Pqa / -Puat / -Pprod).
        System.out.println("Env: " + System.getProperty("env"));
        System.out.println("Base URL: " + System.getProperty("baseUrl"));
        System.out.println("DB URL: " + System.getProperty("dbUrl"));
        //mvn clean test -Puat
        //Env: uat
        //Base URL: https://uat.example.com
        //DB URL: jdbc:postgresql://uat-db:5432/testdb
        DriverManager.getDriver().get("https://www.google.com");
        System.out.println("Title: " + driver.getTitle());
        ExtentLogger.logInfo("title is "+DriverManager.getDriver().getTitle());
    }

    /**
     * Deliberately failing test, useful to confirm that failures are captured
     * in the Extent report and the Surefire output.
     */
    @Test
    public void facebookTest() {
        DriverManager.getDriver().get("https://www.facebook.com");
        ExtentLogger.logInfo("title is "+DriverManager.getDriver().getTitle());
        System.out.println("Title: " + driver.getTitle());
        Assert.fail(); // failing forcefully
    }

    /**
     * Standalone Selenium example (does NOT use the BaseTest driver).
     * It opens Amazon, searches for "iphone", then opens each result in a new
     * window, reads the product title and closes that window.
     */
    @Test
    public void RoughSeleniumAmazon(){

        // Creates its own browser because it is a self-contained demo.
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.amazon.in/");
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));


        //
        By txtSearchBox=By.xpath("//input[@id='twotabsearchtextbox']");

        driver.findElement(txtSearchBox).sendKeys("iphone");
        driver.findElement(txtSearchBox).submit();
        // Remember the original window so we can switch back later.
        String sWindowHandle=driver.getWindowHandle();

        By lnkSearchResults=By.xpath("//span[contains(text(),'iPhone')]/parent::h2/parent::a");

        System.out.println("current tile" +driver.getTitle());
        for(WebElement lnk: driver.findElements(lnkSearchResults)){

            System.out.println(lnk.getText());
            lnk.click(); // opens the product in a new tab/window


            By txtProductTitleSpan=By.xpath("//span[@id='productTitle']");
            System.out.println(driver.getTitle());

            // Walk through all open windows and handle the new one(s).
            for(String s: driver.getWindowHandles()){

                System.out.println(s);
                System.out.println(driver.getTitle());
              if(!s.equals(sWindowHandle)){
                  driver.switchTo().window(s);
                  driver.findElement(txtProductTitleSpan).getText();
                  driver.close();

                  // Go back to the search results page.
                  driver.switchTo().window(sWindowHandle);
              }

            }
        }
        driver.close();
        driver.quit();
    }


    /** Creates a new Excel workbook on disk with one cell ("Suumit"). */
    @Test
    public void TestExcelCreate() throws IOException {
        Workbook workBook=new XSSFWorkbook();
        workBook.createSheet("MyWorkBook").createRow(0).createCell(0).setCellValue("Suumit");
        workBook.write(new FileOutputStream(new File("myExcel.xlsx")));
        workBook.close();
    }


    /**
     * Opens the workbook created above, writes a value and prints every cell
     * using DataFormatter (which handles text, numbers, dates, ...).
     */
    @Test
    public void TestExcelReadWrite() throws IOException {
        Workbook workBook=new XSSFWorkbook(new FileInputStream(new File("myExcel.xlsx")));

        Sheet sheet=workBook.getSheet("MyWorkBook");
        sheet.createRow(1).createCell(1).setCellValue("Amit");
        sheet.createRow(1).createCell(1).setCellValue("Neha");

        //loop
        sheet=workBook.getSheet("MyWorkBook");

        int rows=sheet.getLastRowNum();
        for(int i=0;i<rows;i++){

            int cells=sheet.getRow(i).getLastCellNum();

            for(int j=0;j<cells;j++){

                Cell cell=sheet.getRow(i).getCell(j);
                // DataFormatter turns any cell type into its display string.
                DataFormatter df = new DataFormatter();
                String value = df.formatCellValue(cell); // handles all types
                System.out.print(value + "\t");


            }
            System.out.println("");

        }
        workBook.write(new FileOutputStream(new File("myExcel.xlsx")));
        workBook.close();
    }


}
