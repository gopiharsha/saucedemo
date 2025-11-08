package excelreader;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class excelwriter {
 
	public static void writing(List<String>titles,List<Double>prices,String filename) {
		Workbook workbook=new XSSFWorkbook();
		Sheet sheet=workbook.createSheet("Products");
		Row headerrow=sheet.createRow(0);
	headerrow.createCell(0).setCellValue("product-name");
	headerrow.createCell(1).setCellValue("price");
	int rownum=1;
	for(int i=0;i<titles.size();i++) {
		Row presentrow=sheet.createRow(rownum++);
		presentrow.createCell(0).setCellValue(titles.get(i));
		presentrow.createCell(1).setCellValue(prices.get(i));
		
		
	}
	FileOutputStream fileout=null;
	try {
		fileout = new FileOutputStream(filename);
	} catch (FileNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	try {
		workbook.write(fileout);
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	try {
		workbook.close();
		fileout.close();
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
		
	}
}
