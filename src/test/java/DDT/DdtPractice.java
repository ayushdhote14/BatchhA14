package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class DdtPractice{
	@Test
	public void sender() throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\Admin\\OneDrive\\Documents\\NumbersForDDT.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1"); 
		int row = sh.getPhysicalNumberOfRows();
		int colom = sh.getRow(0).getPhysicalNumberOfCells();
		System.out.println("Row = "+row+" And Column = "+colom);
		Object[][] obj = new Object[row][colom];
		for(int i = 0;i<row;i++) {
			for(int j = 0;j<colom;j++) {
				obj[i][j]=sh.getRow(i).getCell(j).toString();
				if( (int) Double.parseDouble((String) obj[i][j])  % 2 == 0) {
					System.out.println(obj[i][j]+" is even");
				}else {
					System.out.println(obj[i][j]+" is odd");
				}
				
				
				int num = (int) Double.parseDouble((String) obj[i][j]);
				boolean isPrime = true;
				if ( num <= 1) {
					
				    isPrime = false;
				} else {
				    for (int k = 2; k <= Math.sqrt(num); k++) {
				        if (num % k == 0) {
				            isPrime = false;
				            break; 
				        }
				    }
				}

				if (isPrime) {
				    System.out.println(num + " is prime");
				}
				
			}
		}
	}
}
