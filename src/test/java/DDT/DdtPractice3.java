package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class DdtPractice3 {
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
				String original = (String) obj[x][y] ;
				char [] arr = original.toCharArray();
				System.out.println(Arrays.toString(arr));
				boolean[] track = new boolean[arr.length];
				for (int i = 0,cnt =0;i<arr.length ;i++,cnt= 0 ) {
					if(track[i]) continue;
					for (int j = i;j<arr.length;j++ ) {
						if (arr[i]==arr[j]) {
							cnt++;
							track[j] = true;
						}
					}
					System.out.println(arr[i]+" : "+cnt);
				}
			}
		}
	}
}
