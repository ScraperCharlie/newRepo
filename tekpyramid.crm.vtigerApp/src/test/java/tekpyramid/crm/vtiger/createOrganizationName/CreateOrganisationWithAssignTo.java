	package tekpyramid.crm.vtiger.createOrganizationName;

import org.openqa.selenium.WebDriver;

import tekpyramid.crm.vtiger.FileUtility.CommonUtility;
import tekpyramid.crm.vtiger.FileUtility.ExcelUtility;
import tekpyramid.crm.vtiger.JavaUtility.JavaUtility;
import tekpyramid.crm.vtiger.ObjectRepository.CreateNewOrganizationPage;
import tekpyramid.crm.vtiger.ObjectRepository.CreateNewOrganizationWithIndustryAndType;
import tekpyramid.crm.vtiger.ObjectRepository.HomePage;
import tekpyramid.crm.vtiger.ObjectRepository.LogOut;
import tekpyramid.crm.vtiger.ObjectRepository.LoginPage;
import tekpyramid.crm.vtiger.ObjectRepository.OrganizationPage;
import tekpyramid.crm.vtiger.ObjectRepository.PageInfo;
import tekpyramid.crm.vtiger.ObjectRepository.assignToPage;
import tekpyramid.crm.vtiger.WebDriverUtility.WebDriverUtility;

public class CreateOrganisationWithAssignTo {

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
		String newOrgName = elib.getDataFromExcel("org", 1, 0) + jlib.getRandomNumber();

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

		// Homepage Actions
		// Click Organization Link
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();

		// Create Organization
		OrganizationPage createOrgBtn = new OrganizationPage(driver);
		createOrgBtn.getOrgBtn().click();

		// Create new OrgName
		CreateNewOrganizationPage organisationName = new CreateNewOrganizationPage(driver);
		organisationName.verifygetOrgName(newOrgName);

		// get data from excel
		String Industry = elib.getDataFromExcel("org", 1, 1);
		String Type = elib.getDataFromExcel("org", 1, 2);
		String assigned_To = elib.getDataFromExcel("org", 1, 3);

		// create org with industry and type
		CreateNewOrganizationWithIndustryAndType createOrgWithIndusand = new CreateNewOrganizationWithIndustryAndType(
				driver);
		wlib.handleDropdown(createOrgWithIndusand.getEleDropdown1(), Industry);
		wlib.handleDropdown(createOrgWithIndusand.getEleDropdown2(), Type);

//		createOrgWithIndusand.selectIndustry(Industry);
//		createOrgWithIndusand.selectType(Type);

		// click radio btn
		assignToPage assignTo = new assignToPage(driver);
		assignTo.getAssignTo().click();

		// select dropdown
		wlib.handleDropdown(assignTo.getDropDownElement(), assigned_To);

		// click save Btn
		organisationName.getOrgSaveBtn().click();

		// verify the header
		if (PInfo.VerifyCreatedOrganisationPageWithIndusandTypeVisiblity()) {
			System.out.println(newOrgName + " is Created with Industry and Type with Assign to Support Group1");
		} else {
			System.out.println("New organisation is not Created with Industry and Type with Assign to Support Group1");
		}
		// logout
		LogOut logout = new LogOut(driver);
		logout.getUserLogoutLogo().click();
		logout.getSignOutBtn().click();

	}

}
