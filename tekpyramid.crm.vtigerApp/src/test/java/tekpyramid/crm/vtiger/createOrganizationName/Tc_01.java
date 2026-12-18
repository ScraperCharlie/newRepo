package tekpyramid.crm.vtiger.createOrganizationName;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import tekpyramid.crm.vtiger.GenericUtility.BaseClass;
import tekpyramid.crm.vtiger.ObjectRepository.CreateNewOrganizationPage;
import tekpyramid.crm.vtiger.ObjectRepository.HomePage;
import tekpyramid.crm.vtiger.ObjectRepository.OrganizationPage;
import tekpyramid.crm.vtiger.ObjectRepository.PageInfo;
@Listeners(tekpyramid.crm.vtiger.ListenerUtility.ListenerImplementation.class)
public class Tc_01 extends BaseClass {

	@Test(groups= {"RegressionTest","smokeTest"})
	public void Hp_001() throws Throwable {
		HomePage homepage = new HomePage(driver);
		homepage.getOrgLink().click();
		OrganizationPage orgObj = new OrganizationPage(driver);
		orgObj.getOrgBtn().click();

		String Org_name = elib.getDataFromExcel("org", 1, 1) + jlib.getRandomNumber();
		CreateNewOrganizationPage createNewOrganization = new CreateNewOrganizationPage(driver);
		createNewOrganization.verifygetOrgName(Org_name);
		createNewOrganization.getOrgSaveBtn().click();

		PageInfo pnInfo = new PageInfo(driver);
//		Assert.assertTrue(pnInfo.verifyHomePageVisiblity(), "page is visible");
		boolean Actual_value = pnInfo.verifyHomePageVisiblity();
//		String Expected_value = Org_name;
		Assert.assertEquals(
				true,
				Actual_value,"Visible");	
//			if(pnInfo.verifyHomePageVisiblity()) {
//				System.out.println("Header Visible");
//			}else{
//				System.out.println("not visible");
//			};

	}
}
