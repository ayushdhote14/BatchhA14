package PomHrm;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Dashboard {
	@FindBy(xpath = "//span[@class='oxd-userdropdown-tab']")
	private WebElement userDropDown;

	@FindBy(xpath = "(//a[@class='oxd-userdropdown-link'])[4]")
	private WebElement logout;

	@FindBy( xpath = "//span[text()='Admin']")
	private WebElement admin;

	@FindBy(xpath = "//span[text()='PIM']")
	private WebElement pim;

	@FindBy(xpath = "//span[text()='directory']")
	private WebElement directory;

	@FindBy(xpath = "//span[text()='Leave']")
	private WebElement leave;

	@FindBy(xpath = "//button[@title='Assign Leave']")
	private WebElement assignLeave;

	@FindBy(xpath = "//button[@title='My Leave']")
	private WebElement myLeave;

	@FindBy(xpath = "//button[@title='Apply Leave']")
	private WebElement applyLeave;

	@FindBy(xpath = "//button[@title='Leave List']")
	private WebElement leaveList;

	@FindBy(xpath = "//span[text()='Performance']")
	private WebElement performance;

	public WebElement getUserDropDown() {
	return userDropDown;
	}

	public WebElement getLogout() {
	return logout;
	}

	public WebElement getAdmin() {
	return admin;
	}

	public WebElement getPim() {
	return pim;
	}

	public WebElement getDirectory() {
	return directory;
	}

	public WebElement getLeave() {
	return leave;
	}

	public WebElement getAssignLeave() {
	return assignLeave;
	}

	public WebElement getMyLeave() {
	return myLeave;
	}

	public WebElement getApplyLeave() {
	return applyLeave;
	}

	public WebElement getLeaveList() {
	return leaveList;
	}

	public WebElement getPerformance() {
	return performance;
	}
	public Dashboard(WebDriver driver) {
	PageFactory.initElements(driver, this);
	}
}
