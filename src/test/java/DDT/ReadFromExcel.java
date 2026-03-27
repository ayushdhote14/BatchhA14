package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ReadFromExcel {
	@Test
	public void readExcel() throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\Admin\\OneDrive\\Documents\\UserCred1.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1"); 
		String email1 = sh.getRow(0).getCell(0).toString();
		System.out.println(email1);
		String pass1 = sh.getRow(0).getCell(1).toString();
		System.out.println(pass1);
		String email2 = sh.getRow(1).getCell(0).toString();
		System.out.println(email2);
		String pass2 = sh.getRow(1).getCell(1).toString();
		System.out.println(pass2);
		String email3 = sh.getRow(2).getCell(0).toString();
		System.out.println(email3);
		String pass3 = sh.getRow(2).getCell(1).toString();
		System.out.println(pass3);
		
		
	}
}
