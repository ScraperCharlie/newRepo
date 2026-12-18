package tekpyramid.crm.vtiger.createOrganizationName;

import org.testng.Assert;
import org.testng.annotations.Test;

import tekpyramid.crm.vtiger.GenericUtility.BaseClass;
import tekpyramid.crm.vtiger.ObjectRepository.CreateNewOrganizationPage;
import tekpyramid.crm.vtiger.ObjectRepository.CreateNewOrganizationWithIndustryAndType;
import tekpyramid.crm.vtiger.ObjectRepository.HomePage;
import tekpyramid.crm.vtiger.ObjectRepository.OrganizationPage;
import tekpyramid.crm.vtiger.ObjectRepository.PageInfo;
import tekpyramid.crm.vtiger.ObjectRepository.assignToPage;

public class Tc_03 extends BaseClass {
	@Test(groups ={"sanityTest"})
	public void createOrgWithAssignTo() throws Throwable {
		// HomePage Action
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();
		OrganizationPage orgObj = new OrganizationPage(driver);
		orgObj.getOrgBtn().click();

		String Org_name = elib.getDataFromExcel("org", 1, 1) + jlib.getRandomNumber();
		CreateNewOrganizationPage createNewOrganization = new CreateNewOrganizationPage(driver);
		createNewOrganization.verifygetOrgName(Org_name);

		String industry = elib.getDataFromExcel("org", 7, 2);
		String type = elib.getDataFromExcel("org", 7, 3);
		String assignTo = elib.getDataFromExcel("org", 7, 4);
		CreateNewOrganizationWithIndustryAndType createOrgWithIndAndType = new CreateNewOrganizationWithIndustryAndType(
				driver);
		wlib.handleDropdown(createOrgWithIndAndType.getEleDropdown1(), industry);
		wlib.handleDropdown(createOrgWithIndAndType.getEleDropdown2(), type);

		// click radio btn
		assignToPage assign_To = new assignToPage(driver);
		assign_To.getAssignTo().click();
		wlib.handleDropdown(assign_To.getDropDownElement(), assignTo);

		createNewOrganization.getOrgSaveBtn().click();

		PageInfo pnInfo = new PageInfo(driver);
		Assert.assertTrue(pnInfo.VerifyCreatedOrganisationPageWithIndusandTypeVisiblity(), "Page is Visible");
		
	}

}
