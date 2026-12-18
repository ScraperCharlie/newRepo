package tekpyramid.crm.vtiger.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class assignToPage {

	public assignToPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@value = 'T']")
	WebElement assignTo;

	public WebElement getAssignTo() {
		return assignTo;
	}

	@FindBy(xpath = "//select[@name= 'assigned_group_id']")
	WebElement dropDownElement;

	public WebElement getDropDownElement() {
		return dropDownElement;
	}

	// action Dropdown
	// from utility file
}
