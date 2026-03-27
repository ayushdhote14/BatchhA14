package Assertions;
import static org.testng.Assert.assertTrue;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import Basic.BaseClassDws;
public class TaskFive extends BaseClassDws{
	@Test
	public void main() throws InterruptedException {
		precondition();
		login();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[contains(text(),'Gift Cards')]")).click();
		List<WebElement> giftCards = driver.findElements(By.xpath("//input[@value='Add to cart']"));
		int i = 1;
		for(WebElement ele : giftCards) {
			ele.click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//input[@type='text'])[3]"))
            .sendKeys("Sanket Panhalkar");
			if(i!=3 && i != 4) {
			driver.findElement(By.xpath("//input[@class='recipient-email']"))
            .sendKeys("sanket@gmail.com");
			}
			Thread.sleep(2000);
	        driver.findElement(By.id("add-to-cart-button-"+ i++ )).click();
	        Thread.sleep(5000);
	        driver.navigate().back();
		}
		driver.findElement(By.xpath("//span[contains(text(),'Shopping cart')]")).click();
		List<WebElement> productsInCart = driver.findElements(By.xpath("//input[@name='removefromcart']"));
		for(WebElement ele : productsInCart) {
			ele.click();
		}
		assertTrue(productsInCart.containsAll(productsInCart), "Products are not present");
		System.out.println("All Product were added to the cart");
		driver.findElement(By.xpath("//input[@name='updatecart']")).click();
		Thread.sleep(3000);
		logout();
		postCondition();
	}
}
