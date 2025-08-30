package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	
	public String excelUtil(String sheet,int rownum,int cellnum) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/TestData/redIffdata.xlsx");
		Workbook book = WorkbookFactory.create(fis);
		
		 String data = book.getSheet(sheet).getRow(rownum).getCell(cellnum).getStringCellValue();
		 return data;
	}


}
