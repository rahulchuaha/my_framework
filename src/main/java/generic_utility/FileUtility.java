package generic_utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtility {
	
	public String getDataFromPropertyFile(String key) throws IOException {
		
		FileInputStream fis = new FileInputStream("E:\\my_framework\\my_framework\\src\\test\\resources\\properties.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String value =prop.getProperty(key);
		return value;
	}

	public String getDataFromExcelFile(String sheetName, int row, int col) throws EncryptedDocumentException, IOException {
		FileInputStream fis1 = new FileInputStream("C:\\Users\\270374\\Downloads/check.xlsx"); 
		Workbook wb = WorkbookFactory.create(fis1);
		Sheet sh = wb.getSheet(sheetName);
		Row r = sh.getRow(row);
		Cell cell = r.getCell(col);
		String value = cell.getStringCellValue();
		return value;
	}

}
