package com.crm.listeners;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeClass;

public class BaseClassDws {

	public static WebDriver driver = new ChromeDriver();

	@BeforeClass

	public static void precondition() throws InterruptedException {
		String browser = "chrome";
		if(browser.equals("chrome")) {
			driver = new ChromeDriver();
		}
		else if(browser.equals("edge")) {
			driver = new EdgeDriver();
		}
		else if(browser.equals("firefox")) {
			driver = new FirefoxDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Thread.sleep(2000);
		driver.get("https://demowebshop.tricentis.com/");

	}
	public static void login() {
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("ayushdhote142@gmail.com");
		driver.findElement(By.name("Password")).sendKeys("AyushDhote@911");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
	}
	public static void logout() {
		driver.findElement(By.linkText("Log out")).click();
	}
	public static void postCondition() {
		driver.quit();
	}
}
