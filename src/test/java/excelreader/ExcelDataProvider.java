package excelreader;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter; // <--- NEW IMPORT
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelDataProvider { // Renamed class for clarity
    
    // The method to read and return data
    public static Object[][] getExcelData() throws IOException {
        
        FileInputStream file = new FileInputStream("C:/Users/2440860/Downloads/practice.xlsx");
        Workbook workbook = new XSSFWorkbook(file);
        Sheet sheet = workbook.getSheet("Sheet1"); // <--- FIX A
        
        // Use DataFormatter for safe cell value reading
        DataFormatter formatter = new DataFormatter(); 

        int totalDataRows = sheet.getLastRowNum(); // Row index starts at 0, last index is size-1. If header is row 0, data rows are 1 to totalDataRows.
        int totalCols = sheet.getRow(0).getPhysicalNumberOfCells();

        // FIX B: Array size for data is [number of data rows] [number of columns]
        // Since we skip header (row 0), the array size is totalDataRows.
    	Object[][] data = new Object[totalDataRows][totalCols]; 
        
        // FIX C: Loop starts at i=1 (skip header) and uses <= to include the last row.
    	for(int i = 1; i <= totalDataRows; i++) {
    		 Row row = sheet.getRow(i);
             if (row == null) continue; // Skip if the row is empty/null
             
    		 for(int j = 0; j < totalCols; j++) {
                 // FIX D: Use DataFormatter for safe string conversion
    			 String cellValue = formatter.formatCellValue(row.getCell(j)); 
    			 data[i-1][j] = cellValue; // Map Excel row index (1,2,...) to array index (0,1,...)
    		 }
    	}
    	workbook.close();
    	file.close();
    	return data;
    }
}