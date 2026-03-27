package PomHrm;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Admin {
	@FindBy(xpath = "//li[@class='oxd-main-menu-item-wrapper']/a/span[text()='Admin']")
	private WebElement admin_button;
	@FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
	private WebElement su_username;
	@FindBy(xpath = "(//div[@class='oxd-select-text-input'])[1]")
	private WebElement su_userRole;
	@FindBy(xpath = "//input[@placeholder='Type for hints...']")
	private WebElement su_employeeNmae;
	@FindBy(xpath = "(//div[@class='oxd-select-text-input'])[2]")
	private WebElement su_status;
	@FindBy(xpath = "//button[text()=' Reset ']")
	private WebElement su_rest;
	@FindBy(xpath = "//button[text()=' Search ']")
	private WebElement su_search;
	@FindBy(xpath = "//button[text()=' Add ']")  
	private WebElement add_Button;
	
	public Admin(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public WebElement adminButton() {
		return admin_button;
	}
	public WebElement username() {
		return su_username;
	}
	public WebElement userRole() {
		return su_userRole;
	}
	public WebElement employeName() {
		return su_employeeNmae;
	}
	public WebElement status() {
		return su_status;
	}
	public WebElement rest() {
		return su_rest;
	}
	public WebElement search() {
		return su_search;
	}
	public WebElement addButton() {
		return add_Button;
	}
	
}
