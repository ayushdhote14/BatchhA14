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

public class DataProviderAndDDT extends BaseClassDws{
	@DataProvider(name = "dws")
	public Object[][] sender() throws EncryptedDocumentException, IOException{
		
		Object[][] obj = new Object[3][2];
		FileInputStream fis = new FileInputStream("C:\\Users\\Admin\\OneDrive\\Documents\\UserCred1.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1"); 
		obj[0][0] = sh.getRow(0).getCell(0).toString();
		obj[0][1] = sh.getRow(0).getCell(1).toString();
		obj[1][0] = sh.getRow(1).getCell(0).toString();
		obj[1][1] = sh.getRow(1).getCell(1).toString();
		obj[2][0] = sh.getRow(2).getCell(0).toString();
		obj[2][1] = sh.getRow(2).getCell(1).toString();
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
