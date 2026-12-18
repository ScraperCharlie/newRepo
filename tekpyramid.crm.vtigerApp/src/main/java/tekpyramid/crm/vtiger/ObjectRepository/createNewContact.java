package tekpyramid.crm.vtiger.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class createNewContact {

	public createNewContact(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//select[@name = 'salutationtype']")
	private WebElement title;

	public WebElement getTitle() {
		return title;
	}

	@FindBy(xpath = "//input[@name = 'firstname']")
	private WebElement first_Name;

	public WebElement getFirst_Name() {
		return first_Name;
	}

	@FindBy(xpath = "//input[@name = 'lastname']")
	private WebElement last_Name;

	public WebElement getLast_Name() {
		return last_Name;
	}

	@FindBy(xpath = "//input[@id= 'mobile']")
	private WebElement mobile_Number;

	public WebElement getMobile() {
		return mobile_Number;
	}

	@FindBy(xpath = "//input[@title = 'Save [Alt+S]']")
	private WebElement orgContactSaveBtn;

	public WebElement getContactSaveBtn() {
		return orgContactSaveBtn;
	}

	// Bussiness
	public void verifyFirstName(String firstName) {
		first_Name.sendKeys(firstName);
	}

	public void verifyLastName(String lastName) {
		last_Name.sendKeys("Chandra");
	}

	public void verifymobileNumber(String mobileNumber) {
		mobile_Number.sendKeys(mobileNumber);
	}

}
