package Utilities;


import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {

    private Workbook workbook;
    private String filePath = "C:\\Users\\User\\Desktop\\SeleniumCourse\\ERP\\src\\main\\resources\\ERP MasterExcel.xlsx";

    // Constructor (only file path)
    public ExcelUtility() throws IOException {
        FileInputStream fis = new FileInputStream(filePath);
        workbook = WorkbookFactory.create(fis);
        fis.close();
    }

    // Get total rows of a given sheet
    public int getRowCount(String sheetName) {
        Sheet sheet = workbook.getSheet(sheetName);
        return (sheet != null) ? sheet.getPhysicalNumberOfRows() : 0;
    }

    // Get total columns of a given sheet
    public int getColumnCount(String sheetName) {
        Sheet sheet = workbook.getSheet(sheetName);
        return (sheet != null && sheet.getRow(0) != null)
                ? sheet.getRow(0).getPhysicalNumberOfCells()
                : 0;
    }

    // Read cell value
    public String getCellData(String sheetName, int rowNum, int colNum) {
        Sheet sheet = workbook.getSheet(sheetName);
        if (sheet == null) return "";
        Row row = sheet.getRow(rowNum);
        if (row == null) return "";
        Cell cell = row.getCell(colNum);
        if (cell == null) return "";

        DataFormatter formatter = new DataFormatter();
        return formatter.formatCellValue(cell);
    }

    // Write cell value
    public void setCellData(String sheetName, int rowNum, int colNum, String value) throws IOException {
        Sheet sheet = workbook.getSheet(sheetName);
        if (sheet == null) sheet = workbook.createSheet(sheetName);

        Row row = sheet.getRow(rowNum);
        if (row == null) row = sheet.createRow(rowNum);

        Cell cell = row.getCell(colNum);
        if (cell == null) cell = row.createCell(colNum);

        cell.setCellValue(value);

        FileOutputStream fos = new FileOutputStream(filePath);
        workbook.write(fos);
        fos.close();
    }

    // Close workbook
    public void close() throws IOException {
        workbook.close();
    }
}
