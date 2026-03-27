package PomHrm;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Leave {
	public Leave(WebDriver driver) {
	       
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//span[text()='Leave']")
    private WebElement leaveMenu;

    @FindBy(xpath = "//a[text()='Apply']")
    private WebElement applyTab;

    @FindBy(xpath = "//div[@class='oxd-select-text']")
    private WebElement leaveType;

    @FindBy(xpath = "(//input[@placeholder='yyyy-mm-dd'])[1]")
    private WebElement fromDate;

    @FindBy(xpath = "(//input[@placeholder='yyyy-mm-dd'])[2]")
    private WebElement toDate;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement applyBtn;

    // Getters
    public WebElement getLeaveMenu() {
        return leaveMenu;
    }

    public WebElement getApplyTab() {
        return applyTab;
    }

    public WebElement getLeaveType() {
        return leaveType;
    }

    public WebElement getFromDate() {
        return fromDate;
    }

    public WebElement getToDate() {
        return toDate;
    }

    public WebElement getApplyBtn() {
        return applyBtn;
    }
}
