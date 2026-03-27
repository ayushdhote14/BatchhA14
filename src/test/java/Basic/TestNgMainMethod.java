package Basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestNgMainMethod {
	@Test
	public void main() {
		System.out.println("Welcome to TestNg");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
	}
	
}
