package tekpyramid.crm.vtiger.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(name = "user_name")
	private WebElement usernameEdt;

	@FindBy(name = "user_password")
	private WebElement userpasswordEdt;

	@FindBy(id = "submitButton")
	private WebElement userSubmit;

	public WebElement getUsernameEdt() {
		return usernameEdt;
	}

	public WebElement getUserpasswordEdt() {
		return userpasswordEdt;
	}

	public WebElement getUserSubmit() {
		return userSubmit;
	}

	// Rule No 5 Provide Action
	// Bissiness method
	public void loginToApp(String username, String password) {
		usernameEdt.sendKeys(username);
		userpasswordEdt.sendKeys(password);
		userSubmit.click();
	}

}
