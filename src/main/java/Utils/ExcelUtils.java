package Utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


public class ExcelUtils {
	public static Object[][] getdata(String path, String sheetname) throws EncryptedDocumentException, IOException{
		
		try (FileInputStream fis = new FileInputStream(path);
	             Workbook workbook = WorkbookFactory.create(fis)) {
				
				Sheet sheet = workbook.getSheet(sheetname);
				int rowCount = sheet.getLastRowNum();
	            int colCount = sheet.getRow(0).getLastCellNum();
	            
	            Object[][] data = new Object[rowCount][colCount];
	            DataFormatter formatter = new DataFormatter();
	            
	            
	            for (int i = 0; i < rowCount; i++) {
	                Row row = sheet.getRow(i + 1); // Skip header row
	                for (int j = 0; j < colCount; j++) {
	                    data[i][j] = formatter.formatCellValue(row.getCell(j));
	                }
	            }
	            
	            return data;
			}
           
		}
	}

