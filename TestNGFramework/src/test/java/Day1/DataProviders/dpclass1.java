package Day1.DataProviders;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

public class dpclass1 {

    @DataProvider(name = "excelLoginData")
    public static Object[][] getData() throws Exception {

        String path = "C:\\Users\\Dell\\Downloads\\testdata 1.xlsx";
        String sheetName = "Login";

        try (FileInputStream fis = new FileInputStream(path);
             Workbook workbook = new XSSFWorkbook(fis)) {

            // Try the sheet by name first
            Sheet sheet = workbook.getSheet(sheetName);

            // Fallback: use the first sheet if "Login" is not found
            if (sheet == null) {
                System.out.println("Sheet '" + sheetName + "' not found. Using first sheet: "
                        + workbook.getSheetName(0));
                sheet = workbook.getSheetAt(0);
            }

            int rowCount = sheet.getLastRowNum();            // excludes header row
            int colCount = sheet.getRow(0).getLastCellNum(); // columns in header row

            Object[][] data = new Object[rowCount][colCount];
            DataFormatter formatter = new DataFormatter();   // reads any cell as text

            for (int i = 1; i <= rowCount; i++) {
                Row row = sheet.getRow(i);
                for (int j = 0; j < colCount; j++) {
                    // row can be null for blank rows, cell can be null for blank cells
                    if (row == null || row.getCell(j) == null) {
                        data[i - 1][j] = "";
                    } else {
                        data[i - 1][j] = formatter.formatCellValue(row.getCell(j));
                    }
                }
            }
            return data;
        }
    }
}