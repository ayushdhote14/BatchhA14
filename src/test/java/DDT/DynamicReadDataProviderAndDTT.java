package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Basic.BaseClassDws;

public class DynamicReadDataProviderAndDTT extends BaseClassDws{
	@DataProvider(name = "dws")
	public Object[][] sender() throws EncryptedDocumentException, IOException{
		FileInputStream fis = new FileInputStream("C:\\Users\\Admin\\OneDrive\\Documents\\UserCred1.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1"); 
		int row = sh.getPhysicalNumberOfRows();
		int colom = sh.getRow(0).getPhysicalNumberOfCells();
		System.out.println("Row = "+row+" And Column = "+colom);
		Object[][] obj = new Object[row][colom];
		for(int i = 0;i<row;i++) {
			for(int j = 0;j<colom;j++) {
				obj[i][j]=sh.getRow(i).getCell(j).toString();
			}
		}
		return obj;
	}
	@Test(dataProvider = "dws")
	public void reciever(String username,String password) throws InterruptedException {
		precondition();
		Thread.sleep(2000);
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys(username);
		driver.findElement(By.name("Password")).sendKeys(password);
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		Thread.sleep(3000);
		postCondition();
	}
}
