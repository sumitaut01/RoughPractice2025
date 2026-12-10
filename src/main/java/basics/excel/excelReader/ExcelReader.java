package basics.excel.excelReader;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/**
 * Read every cell of an .xlsx with POI: open the file, fetch the sheet, then walk rows and
 * cells. Reads "ReadExcel.xlsx" / sheet "Sheet1".
 *
 * <p>NOTE: (1) {@code getLastRowNum()} is the last INDEX, so looping {@code i < totalRows}
 * skips the final row; use {@code <=}. (2) {@code getStringCellValue()} throws for
 * numeric cells - use a {@link org.apache.poi.ss.usermodel.DataFormatter} as in
 * {@link basics.excel.ReadExcel}.
 */
public class ExcelReader {

    public static void main(String[] args) throws IOException {
        FileInputStream fis=new FileInputStream("ReadExcel.xlsx");
        Workbook workbook=new XSSFWorkbook(fis);

        Sheet sheet =workbook.getSheet("Sheet1");

        int totalRows=sheet.getLastRowNum();
        System.out.println("totalRows are:"+totalRows);

        for(int i=0;i<totalRows;i++){

            Row row=sheet.getRow(i);
            int totalColinRow=row.getLastCellNum();
            for(int j=0;j<totalColinRow;j++){

                String data=row.getCell(j).getStringCellValue();
               // DataFormatter df=new DataFormatter();

                System.out.print(data+" ");
            }

            System.out.println(" ");

//totalRows are:3
//username password active
//sumit pwd yes
//amit pwd no

        }

    }

}
