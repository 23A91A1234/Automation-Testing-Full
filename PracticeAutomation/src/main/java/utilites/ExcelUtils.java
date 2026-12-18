package utilites;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

    public static Object[][] getExcelData(
            String filePath, String sheetName) throws Exception {
        return getExcelData(filePath, sheetName, Integer.MAX_VALUE);
    }

    public static Object[][] getExcelData(
            String filePath, String sheetName, int maxRows) throws Exception {

        if (maxRows <= 0) {
            throw new IllegalArgumentException("maxRows must be greater than zero");
        }

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new IllegalArgumentException(
                        "Sheet not found: " + sheetName);
            }

            int cols = sheet.getRow(0).getLastCellNum();
            DataFormatter formatter = new DataFormatter();
            List<Object[]> data = new ArrayList<>();

            for (int i = 1;
                 i <= sheet.getLastRowNum() && data.size() < maxRows;
                 i++) {

                Row row = sheet.getRow(i);
                Object[] values = new Object[cols];
                boolean hasValue = false;

                for (int j = 0; j < cols; j++) {

                    Cell cell = row == null ? null : row.getCell(j);
                    String value = formatter.formatCellValue(cell);
                    values[j] = value;
                    hasValue |= !value.isBlank();
                }

                if (hasValue) {
                    data.add(values);
                }
            }

            return data.toArray(new Object[0][]);
        }
    }
}