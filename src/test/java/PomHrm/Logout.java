package PomHrm;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Logout {
	@FindBy(xpath = "//p[@class='oxd-userdropdown-name']")
	private WebElement userIcon;
	@FindBy(xpath = "(//a[@role='menuitem'])[4]")
	private WebElement logout_Button;
	
	public Logout(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public WebElement userIcon() {
		return userIcon;
	}
	public WebElement logoutButton() {
		return logout_Button;
	}
}
