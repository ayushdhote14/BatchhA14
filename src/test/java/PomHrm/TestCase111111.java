package PomHrm;
import static org.testng.Assert.assertEquals;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
public class TestCase111111 {
	@Test
	public void main() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Thread.sleep(2000);
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(1000);
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.cssSelector("input[type='password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		driver.findElement(By.xpath("//li[@class='oxd-main-menu-item-wrapper']/a/span[text()='Admin']")).click();
		driver.findElement(By.xpath("//button[text()=' Add ']")).click();
		driver.findElement(By.xpath("(//div[@tabindex='0'])[1]")).click();
		Actions act = new Actions(driver);
		act.keyDown(Keys.ARROW_DOWN).perform();
		act.keyDown(Keys.ENTER).perform();
		driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("john");
		Thread.sleep(10000);
		act.keyDown(Keys.ARROW_DOWN).perform();
		act.keyDown(Keys.ENTER).perform();
		driver.findElement(By.xpath("(//div[@tabindex='0'])[2]")).click();
		act.keyDown(Keys.ARROW_DOWN).perform();
		act.keyDown(Keys.ENTER).perform();
		String name = "Ayush"+ (int)(Math.random()*100);
		driver.findElement(By.xpath("(//input[@autocomplete='off'])[1]")).sendKeys(name);
		driver.findElement(By.xpath("(//input[@autocomplete='off'])[2]")).sendKeys("Ayush@111");
		driver.findElement(By.xpath("(//input[@autocomplete='off'])[3]")).sendKeys("Ayush@111");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(7000);
		String user = driver.findElement(By.xpath("//div[text()='"+name+"']")).getText();
		assertEquals(user, name,"user "+ name +" not found");
		System.out.println("user "+ name +" found.");
		driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).click();
		driver.findElement(By.xpath("(//a[@role='menuitem'])[4]")).click();
		driver.quit();
	}
}
