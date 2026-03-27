package Basic;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class TestCase4 extends BaseClassDws{
	@SuppressWarnings("unused")
	@Test
	public void test4() throws InterruptedException,StaleElementReferenceException {
		precondition();
		login();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//a[contains(text(),'Digital downloads')])[1]")).click();
		Thread.sleep(3000);
		WebElement multi = driver.findElement(By.xpath("//select[@id='products-orderby']"));
		Select sel = new Select(multi);
		List<WebElement> options = sel.getOptions();
		for (int i = 0; i < options.size(); i++) {

		    multi = driver.findElement(By.id("products-orderby"));
		    sel = new Select(multi);

		    sel.selectByIndex(i);

		    System.out.println(sel.getFirstSelectedOption().getText());

		    Thread.sleep(1000);
		}
		Thread.sleep(2000);
		WebElement multi1 = driver.findElement(By.xpath("//span[text()='Display']/following-sibling::select"));
		Select sel1 = new Select(multi1);
		List<WebElement> options1 = sel1.getOptions();
		int j = 0;
		for(WebElement ele1:options1) {
			multi1 = driver.findElement(By.xpath("//span[text()='Display']/following-sibling::select"));
			sel1 = new Select(multi1);
			sel1.selectByIndex(j++);
			Thread.sleep(1000);
		}
		Thread.sleep(2000);
		WebElement multi2 = driver.findElement(By.xpath("//select[@id='products-viewmode']"));
		Select sel2 = new Select(multi2);
		List<WebElement> options2 = sel2.getOptions();
		int k = 0;
		for(WebElement ele2:options2) {
			multi2 = driver.findElement(By.xpath("//select[@id='products-viewmode']"));
			sel2 = new Select(multi2);
			sel2.selectByIndex(k++);
			Thread.sleep(1000);
		}
		logout();
		postCondition();
		
	}
}
