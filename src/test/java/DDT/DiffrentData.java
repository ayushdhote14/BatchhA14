package DDT;

import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Basic.BaseClassDws;

public class DiffrentData extends BaseClassDws{
	@DataProvider(name = "dws")
	public Object[][] sender(){
		
		Object[][] obj = new Object[3][2];
		obj[0][0] = "ayushdhote142@gmail.com";
		obj[0][1] = "AyushDhote@911";
		obj[1][0] = "ayushdhote142@gmail.com";
		obj[1][1] = "AyushDhote@911";
		obj[2][0] = "ayushdhote142@gmail.com";
		obj[2][1] = "AyushDhote@911";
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
