package tekpyramid.crm.vtiger.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateNewOrganizationPage {
	
	public CreateNewOrganizationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(name = "accountname")
	private WebElement OrgName;

	public WebElement getOrgName() {
		return OrgName;
	}
	
	@FindBy(xpath = "//input[@title = 'Save [Alt+S]']")
	private WebElement orgSaveBtn;
	
	public WebElement getOrgSaveBtn() {
		return orgSaveBtn;
	}

	public void verifygetOrgName(String newOrgName) {
		OrgName.sendKeys(newOrgName);
	}
	
	
}
