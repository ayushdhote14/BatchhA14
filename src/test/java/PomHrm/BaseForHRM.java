package PomHrm;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
public class BaseForHRM {
	public static WebDriver driver;
	static String browser;
	static String url;
	static String username;
	static String password;
	public static void preconditions() throws IOException, InterruptedException {
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(".\\src\\test\\java\\hrmConfig.properties");
		prop.load(fis);
		browser = prop.getProperty("browser");
		url = prop.getProperty("url");
		username = prop.getProperty("username");
		password = prop.getProperty("password");
		if(browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Thread.sleep(2000);
		driver.get(url);
	}
	public static void login() {
		Login log = new Login(driver);
		log.username().sendKeys(username);
		log.password().sendKeys(password);
		log.loginButton().click();
	}
	public static void logout() {
		Logout lgout = new Logout(driver);
		lgout.userIcon().click();
		lgout.logoutButton().click();
	}
	public static void postCondition() {
		driver.quit();
	}
	
}
