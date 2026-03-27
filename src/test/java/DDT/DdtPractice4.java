package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class DdtPractice4 {
	@Test
	public void sender() throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\Admin\\OneDrive\\Documents\\NamesForSelenium.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1"); 
		int row = sh.getPhysicalNumberOfRows();
		int colom = sh.getRow(0).getPhysicalNumberOfCells();
		System.out.println("Row = "+row+" And Column = "+colom);
		Object[][] obj = new Object[row][colom];
		for(int x = 0;x<row;x++) {
			for(int y = 0;y<colom;y++) {
				obj[x][y]=sh.getRow(x).getCell(y).toString();
				String input = (String) obj[x][y] ;
				StringBuilder result = new StringBuilder();

				for (int i = 0; i < input.length(); i++) {
				    char current = input.charAt(i);
				    if (result.indexOf(String.valueOf(current)) == -1) {
				        result.append(current);
				    }
				}

				System.out.println(result.toString());
			}
		}
	}
}
