package PomHrm;
import java.awt.AWTException;
import java.io.IOException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
public class FirstAdminModuleActions extends BaseForHRM{
	@Test
	public void main() throws IOException, InterruptedException, AWTException {
		preconditions();
		login();
		Admin admin = new Admin(driver);
		admin.adminButton().click();
		admin.username().sendKeys("Ayush");
		Thread.sleep(2000);
		admin.userRole().click();
		Actions act = new Actions(driver);
		act.keyDown(Keys.ARROW_DOWN).perform();
		act.keyDown(Keys.ENTER).perform();
		admin.employeName().sendKeys("Lisa");
		Thread.sleep(2000);
		act.keyDown(Keys.ARROW_DOWN).perform();
		act.keyDown(Keys.ENTER).perform();
		admin.status().click();
		act.keyDown(Keys.ARROW_DOWN).perform();
		act.keyDown(Keys.ENTER).perform();
		admin.search().click();
		Thread.sleep(3000);
		logout();
		postCondition();
	}
}
