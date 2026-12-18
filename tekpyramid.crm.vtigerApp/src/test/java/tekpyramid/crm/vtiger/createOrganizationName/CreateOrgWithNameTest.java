package tekpyramid.crm.vtiger.createOrganizationName;

import org.openqa.selenium.WebDriver;

import tekpyramid.crm.vtiger.FileUtility.CommonUtility;
import tekpyramid.crm.vtiger.FileUtility.ExcelUtility;
import tekpyramid.crm.vtiger.JavaUtility.JavaUtility;
import tekpyramid.crm.vtiger.ObjectRepository.CreateNewOrganizationPage;
import tekpyramid.crm.vtiger.ObjectRepository.HomePage;
import tekpyramid.crm.vtiger.ObjectRepository.LogOut;
import tekpyramid.crm.vtiger.ObjectRepository.LoginPage;
import tekpyramid.crm.vtiger.ObjectRepository.OrganizationPage;
import tekpyramid.crm.vtiger.ObjectRepository.PageInfo;
import tekpyramid.crm.vtiger.WebDriverUtility.WebDriverUtility;

public class CreateOrgWithNameTest {

	public static void main(String[] args) throws Throwable {
		
		// Import all utility
		WebDriverUtility wlib = new WebDriverUtility();
		CommonUtility flib = new CommonUtility();
		ExcelUtility elib = new ExcelUtility();
		JavaUtility jlib =new JavaUtility();
		
		// Launching the Browser
		WebDriver driver = wlib.launchBrowser();
		wlib.pageMaximize(driver);
		
		// get URL
		String URL = flib.getDataFromPropertiesFile("url");
		driver.get(URL);
		wlib.waitForPageToLoad(driver);
		
		// Random No from excel
		String newOrgName = elib.getDataFromExcel("org", 1, 0)+jlib.getRandomNumber();
		
		// Login Page
		LoginPage lp = new LoginPage(driver);
		lp.loginToApp("admin","admin");
		
		// verify the HomePage
		PageInfo PInfo = new PageInfo(driver);
		if(PInfo.verifyHomePageVisiblity()) {
			System.out.println("Entered into Homepage");
		}else {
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
		// click save Btn
		organisationName.getOrgSaveBtn().click();
		
		// verify the created OrgPage Header
//		PageInfo createOrgInfo = new PageInfo(driver);
		if(PInfo.verifycreatedOrganisationPageVisiblity()) {
			System.out.println(newOrgName + " is Created");
		}else {
			System.out.println(" is not Created");
		}
		
		// logout
		LogOut logout = new LogOut(driver);
		logout.getUserLogoutLogo().click();
		logout.getSignOutBtn().click();
	}

}
