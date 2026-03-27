package Assertions;


import static org.testng.Assert.assertTrue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Basic.BaseClassDws;

public class TaskTwo extends BaseClassDws{
	@Test
	public void main() throws InterruptedException {
		precondition();
		login();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//a[contains(text(),'Digital downloads')])[1]")).click();
		Thread.sleep(3000);
		List<WebElement> products = driver.findElements(By.xpath("//input[@value='Add to cart']"));
		for (WebElement web : products) {
			web.click();
			Thread.sleep(2000);
		}
		Thread.sleep(5000);
		driver.findElement(By.xpath("//a[@class='ico-cart']")).click();
		List<WebElement> prices = driver.findElements(By.xpath("//span[@class='product-unit-price']"));
		List<Double> price = new ArrayList<>();
		for(WebElement ele : prices) {
			price.add(Double.parseDouble(ele.getText()));
		}
		double largest = Collections.max(price);
		System.out.println(largest);
		WebElement selected = driver.findElement(By.xpath("(//span[contains(text(),'"+largest+"')])[2]/parent::td/preceding-sibling::td[3]/input"));
		selected.click();
		assertTrue(selected.isSelected(), "item is not  removed");
		System.out.println("Item is removed");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@name='updatecart']")).click();
		Thread.sleep(4000);
		logout();
		postCondition();
	}
}

