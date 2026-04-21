package utils;

import org.apache.poi.xssf.usermodel.*;
import java.io.FileInputStream;

public class ExcelReader {

    public static Object[][] getData(String sheet) {
        try {
            FileInputStream fis = new FileInputStream("src/main/resources/testdata.xlsx");
            XSSFWorkbook wb = new XSSFWorkbook(fis);
            XSSFSheet sh = wb.getSheet(sheet);

            int rows = sh.getPhysicalNumberOfRows();
            int cols = sh.getRow(0).getPhysicalNumberOfCells();

            Object[][] data = new Object[rows - 1][cols];

            for (int i = 1; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    data[i - 1][j] = sh.getRow(i).getCell(j).toString();
                }
            }

            wb.close();
            return data;

        } catch (Exception e) {
            return null;
        }
    }
}