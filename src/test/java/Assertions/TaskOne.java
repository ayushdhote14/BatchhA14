package Assertions;
import static org.testng.Assert.assertTrue;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Basic.BaseClassDws;

public class TaskOne extends BaseClassDws{
	@Test
	public void main() throws InterruptedException {
		precondition();
		login();
		WebElement excellent = driver.findElement(By.id("pollanswers-1"));
		excellent.click();
		assertTrue(excellent.isSelected(), "is not selected");
		System.out.println("excellent is selected");
		WebElement good = driver.findElement(By.id("pollanswers-2"));
		good.click();
		assertTrue(good.isSelected(), "is not selected");
		System.out.println("good is selected");
		WebElement poor = driver.findElement(By.id("pollanswers-3"));
		poor.click();
		assertTrue(poor.isSelected(), "is not selected");
		System.out.println("poor is selected");
		WebElement veryBad = driver.findElement(By.id("pollanswers-4"));
		veryBad.click();
		assertTrue(veryBad.isSelected(), "is not selected");
		System.out.println("very Bad is selected");
		logout();
		postCondition();
		
	}
}
