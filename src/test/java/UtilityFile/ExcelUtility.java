package UtilityFile;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {

	 private Workbook workbook;
	    private Sheet sheet;

	    public ExcelUtility(String filePath, String sheetName) throws IOException {
	        FileInputStream fis = new FileInputStream(filePath);
	        workbook = WorkbookFactory.create(fis);
	        sheet = workbook.getSheet(sheetName);
	    }

	    // Get total rows
	    public int getRowCount() {
	        return sheet.getLastRowNum() + 1;
	    }

	    // Get total columns
	    public int getColCount() {
	        return sheet.getRow(0).getLastCellNum();
	    }

	    // Get cell data
	    public String getCellData(int row, int col) {
	        Cell cell = sheet.getRow(row).getCell(col);
	        if (cell == null) return "";
	        switch (cell.getCellType()) {
	            case STRING:
	            	 return cell.getStringCellValue().trim();
	            case NUMERIC:
	                return String.valueOf((long) cell.getNumericCellValue());
	            case BOOLEAN:
	                return String.valueOf(cell.getBooleanCellValue());
	            default:
	                return "";
	        }
	    }

	    // Convert Excel sheet to 2D array (for DataProvider)
	    public Object[][] getSheetData(int expectedCols) {
	        int rows = getRowCount();
	        Object[][] data = new Object[rows - 1][expectedCols]; // skip header

	        for (int r = 1; r < rows; r++) {   // start from 1 to skip header
	            for (int c = 0; c < expectedCols; c++) {
	                data[r - 1][c] = getCellData(r, c);
	            }
	        }
	        return data;
	    }
}
