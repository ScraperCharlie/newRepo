package tekpyramid.crm.vtiger.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogOut {

	public LogOut(WebDriver driver) {
		PageFactory.initElements(driver , this);
	}
	@FindBy(xpath = "//img[@src = 'themes/softed/images/user.PNG']")
	private WebElement userLogoutLogo;

	public WebElement getUserLogoutLogo() {
		return userLogoutLogo;
	}

	@FindBy(linkText = "Sign Out")
	WebElement signOutBtn;

	public WebElement getSignOutBtn() {
		return signOutBtn;
	}

	// business
//	public void verifyuserLogoutLogo() {
//		userLogoutLogo.click();
//	}
}
