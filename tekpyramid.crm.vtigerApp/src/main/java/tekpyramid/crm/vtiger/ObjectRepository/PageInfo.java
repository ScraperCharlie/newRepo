package tekpyramid.crm.vtiger.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PageInfo {
	
	public PageInfo(WebDriver driver) {
		PageFactory.initElements(driver, this );
	}

	@FindBy(xpath = "//a[@class= 'hdrLink']")
	WebElement HomePageVisiblity;

	public WebElement getHomePageVisiblity() {
		return HomePageVisiblity;
	}
	@FindBy(xpath = "//span[@class = 'dvHeaderText']")
	private WebElement createdOrganisationPageVisiblity;
	
	public WebElement getcreatedOrganisationPageVisiblity() {
		return createdOrganisationPageVisiblity;
	}
	@FindBy(xpath = "//span[@class = 'dvHeaderText']")
	private WebElement createdOrganisationPageWithIndusandTypeVisiblity;
	
	public WebElement createdOrganisationPageWithIndusandTypeVisiblity() {
		return createdOrganisationPageWithIndusandTypeVisiblity;
	}
	
	
	// Bussiness method
	public boolean verifyHomePageVisiblity() {
	return	HomePageVisiblity.isDisplayed();
	}
	public boolean verifycreatedOrganisationPageVisiblity() {
		return	createdOrganisationPageVisiblity.isDisplayed();
	}
	public boolean VerifyCreatedOrganisationPageWithIndusandTypeVisiblity() {
		return createdOrganisationPageWithIndusandTypeVisiblity.isDisplayed();
	}
}

