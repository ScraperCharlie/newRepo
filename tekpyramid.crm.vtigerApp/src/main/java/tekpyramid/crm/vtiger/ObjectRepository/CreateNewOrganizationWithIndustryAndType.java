package tekpyramid.crm.vtiger.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CreateNewOrganizationWithIndustryAndType {

	public CreateNewOrganizationWithIndustryAndType(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//select[@name = 'industry']")
	private WebElement eleDropdown1;

	public WebElement getEleDropdown1() {
		return eleDropdown1;
	}

	@FindBy(xpath = "//select[@name = 'accounttype']")
	private WebElement eleDropdown2;

	public WebElement getEleDropdown2() {
		return eleDropdown2;
	}

	// Action
	// from utility file
}
