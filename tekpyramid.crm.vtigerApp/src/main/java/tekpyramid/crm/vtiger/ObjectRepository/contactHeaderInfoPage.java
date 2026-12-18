package tekpyramid.crm.vtiger.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class contactHeaderInfoPage {
	public contactHeaderInfoPage(WebDriver driver) {
		PageFactory.initElements(driver , this);
	}

	@FindBy(xpath = "//span[@class = 'dvHeaderText']")
	private WebElement createdContactHeaderInfo;

	public WebElement getCreatedContactHeaderInfo() {
		return createdContactHeaderInfo;

	}

	// action
	public String VerifygetCreatedContactHeaderInfo(String firstName ,String lastName) {
		return createdContactHeaderInfo.getText();
	}

}
