package Basic;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
public class TestCase2 extends BaseClassDws{
	@Test
	public void test2() throws InterruptedException {
		precondition();
		login();
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		String parent = driver.getWindowHandle();
		act.keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).perform();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Facebook']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[text()='Twitter']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[text()='YouTube']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[text()='Google+']")).click();
		Thread.sleep(3000);
		Set<String> allHandles = driver.getWindowHandles();
		String facebook_url = "https://www.facebook.com/nopCommerce";
		for (String str : allHandles) {
			driver.switchTo().window(str);
			String actual_url = driver.getCurrentUrl();
			if (facebook_url.equals(actual_url)) {
				Thread.sleep(2000);
				driver.findElement(By.xpath("(//input[@name='email'])[2]")).sendKeys("ayushdhote142@gmail.com");
				driver.findElement(By.xpath("(//input[@name='pass'])[2]")).sendKeys("Ayushhhhh@45");
				Thread.sleep(2000);
			}
		}
		driver.switchTo().window(parent);
        Thread.sleep(5000);
		logout();
		postCondition();
	}
}
