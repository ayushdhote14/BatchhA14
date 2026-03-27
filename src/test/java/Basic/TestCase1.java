package Basic;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class TestCase1 extends BaseClassDws{
	@Test
	public void test1() throws InterruptedException {
		precondition();
		login();
		Thread.sleep(2000);
        driver.findElement(By.xpath("//a[contains(text(),'Gift Cards')]")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("(//input[@value='Add to cart'])[1]")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("(//input[@type='text'])[3]"))
              .sendKeys("Sanket Panhalkar");
        driver.findElement(By.xpath("//input[@class='recipient-email']"))
              .sendKeys("sanket@gmail.com");
        Thread.sleep(1000);
        driver.findElement(By.xpath("//input[@id='addtocart_1_EnteredQuantity']")).clear();
        driver.findElement(By.xpath("//input[@id='addtocart_1_EnteredQuantity']")).sendKeys("2"); 
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@id='add-to-cart-button-1']")).click();
        Thread.sleep(5000);
        driver.findElement(By.xpath("//span[contains(text(),'Shopping cart')]")).click();
        Thread.sleep(5000);
		logout();
		postCondition();
		
	}
}
