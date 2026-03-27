package Assertions;
import static org.testng.Assert.assertTrue;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import Basic.BaseClassDws;
public class TaskThree extends BaseClassDws{
	@Test
	public void main() throws InterruptedException {
		precondition();
		login();
		Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("(//input[@type='text'])[3]"))
              .sendKeys("Sanket Panhalkar");
        driver.findElement(By.xpath("//input[@class='recipient-email']"))
              .sendKeys("sanket@gmail.com");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@id='add-to-cart-button-2']")).click();
        Thread.sleep(5000);
        driver.findElement(By.xpath("//span[contains(text(),'Shopping cart')]")).click();
        WebElement giftCard = driver.findElement(By.xpath("(//a[contains(text(),'$25 Virtual Gift Card')])[2]/parent::td/preceding-sibling::td/input"));
        giftCard.click();
        assertTrue(giftCard.isSelected(), "gift card is not present");
        System.out.println("Gift card is presnt in the shopping cart");
        driver.findElement(By.xpath("//input[@name='updatecart']")).click();
        Thread.sleep(3000);
		logout();
		postCondition();
	}
}
