package utils;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;

public class ExcelReader {

    public static String getCellData(String sheetName, int rowNum, int colNum) {

        String value = "";

        try {
            FileInputStream fis = new FileInputStream(Constants.TEST_DATA_PATH);
            Workbook workbook = WorkbookFactory.create(fis);
            Sheet sheet = workbook.getSheet(sheetName);

            DataFormatter formatter = new DataFormatter();
            value = formatter.formatCellValue(sheet.getRow(rowNum).getCell(colNum));

            workbook.close();
            fis.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return value;
    }
}