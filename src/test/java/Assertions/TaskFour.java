package Assertions;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
import Basic.BaseClassDws;
public class TaskFour extends BaseClassDws{
	@Test
	public void main() throws InterruptedException {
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
		String facebook = "https://www.facebook.com/nopCommerce";
		String twitter = "https://x.com/nopCommerce";
		String youTube = "https://www.youtube.com/user/nopCommerce";
		String google = "https://workspaceupdates.googleblog.com/2023/04/new-community-features-for-google-chat-and-an-update-currents%20.html";
		Set<String> allHandles = driver.getWindowHandles();
		for (String str : allHandles) {
			driver.switchTo().window(str);
			String actual_url = driver.getCurrentUrl();
			if (facebook.equals(actual_url)) {
				System.out.println("facebook is opened in new tab");
			}else if(twitter.equals(actual_url)) {
				System.out.println("twitter is opened in new tab");
			}
			else if(youTube.equals(actual_url)) {
				System.out.println("YouTube is opened in new tab");
			}
			else if(google.equals(actual_url)) {
				System.out.println("google is opened in new tab");
			}
		}
		driver.switchTo().window(parent);
		logout();
		postCondition();
	}
}
