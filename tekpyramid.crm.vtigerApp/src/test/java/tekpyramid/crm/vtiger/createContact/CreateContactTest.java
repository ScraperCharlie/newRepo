package tekpyramid.crm.vtiger.createContact;

import org.openqa.selenium.WebDriver;

import tekpyramid.crm.vtiger.FileUtility.CommonUtility;
import tekpyramid.crm.vtiger.FileUtility.ExcelUtility;
import tekpyramid.crm.vtiger.JavaUtility.JavaUtility;
import tekpyramid.crm.vtiger.ObjectRepository.ContactPage;
import tekpyramid.crm.vtiger.ObjectRepository.CreateNewOrganizationPage;
import tekpyramid.crm.vtiger.ObjectRepository.CreateNewOrganizationWithIndustryAndType;
import tekpyramid.crm.vtiger.ObjectRepository.HomePage;
import tekpyramid.crm.vtiger.ObjectRepository.LogOut;
import tekpyramid.crm.vtiger.ObjectRepository.LoginPage;
import tekpyramid.crm.vtiger.ObjectRepository.OrganizationPage;
import tekpyramid.crm.vtiger.ObjectRepository.PageInfo;
import tekpyramid.crm.vtiger.ObjectRepository.contactHeaderInfoPage;
import tekpyramid.crm.vtiger.ObjectRepository.createNewContact;
import tekpyramid.crm.vtiger.WebDriverUtility.WebDriverUtility;

public class CreateContactTest {

	public static void main(String[] args) throws Throwable {

		// Import all utility
		WebDriverUtility wlib = new WebDriverUtility();
		CommonUtility flib = new CommonUtility();
		ExcelUtility elib = new ExcelUtility();
		JavaUtility jlib = new JavaUtility();

		// Launching the Browser
		WebDriver driver = wlib.launchBrowser();
		wlib.pageMaximize(driver);

		// get URL
		String URL = flib.getDataFromPropertiesFile("url");
		driver.get(URL);
		wlib.waitForPageToLoad(driver);

		// Random No from excel
//		String newOrgName = elib.getDataFromExcel("org", 1, 2) + jlib.getRandomNumber();
		String title = elib.getDataFromExcel("org", 1, 4);
		String firstName = elib.getDataFromExcel("org", 1, 5);
		String lastName = elib.getDataFromExcel("org", 1, 6);
		String mobileNumber = elib.getDataFromExcel("org", 1, 7);

		// Login Page
		LoginPage lp = new LoginPage(driver);
		lp.loginToApp("admin", "admin");

		// verify the HomePage
		PageInfo PInfo = new PageInfo(driver);
		if (PInfo.verifyHomePageVisiblity()) {
			System.out.println("Entered into Homepage");
		} else {
			System.out.println("Not Entered into Homepage");
		}

		// click contact link
		HomePage hp = new HomePage(driver);
		hp.getContactLink().click();

		// click on btn
		ContactPage contact = new ContactPage(driver);
		contact.getContactBtn().click();

		// Creating contact
		createNewContact createContact = new createNewContact(driver);
		wlib.handleDropdown(createContact.getTitle(), title);
		createContact.verifyFirstName(firstName);
		createContact.verifyLastName(lastName);
		createContact.verifymobileNumber(mobileNumber);

		// save contact details
		createContact.getContactSaveBtn().click();

		contactHeaderInfoPage contactHeaderInfo = new contactHeaderInfoPage(driver);
		if (contactHeaderInfo.getCreatedContactHeaderInfo().isDisplayed()) {
			System.out.println(firstName + lastName + " Contact is Created");
		} else {
			System.out.println("Contact is not Created");
		}

		// logout
		LogOut logout = new LogOut(driver);
		logout.getUserLogoutLogo().click();
		logout.getSignOutBtn().click();

	}

}
