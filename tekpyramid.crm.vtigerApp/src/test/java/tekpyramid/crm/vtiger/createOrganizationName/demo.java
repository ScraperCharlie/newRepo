package tekpyramid.crm.vtiger.createOrganizationName;

import org.testng.annotations.Test;
import tekpyramid.crm.vtiger.GenericUtility.BaseClass;
import tekpyramid.crm.vtiger.ObjectRepository.CreateNewOrganizationPage;
import tekpyramid.crm.vtiger.ObjectRepository.HomePage;
import tekpyramid.crm.vtiger.ObjectRepository.OrganizationPage;
import tekpyramid.crm.vtiger.dataProviderUtility.dataProvider;

public class demo extends BaseClass {
	@Test(dataProvider = "orgDetails", dataProviderClass = dataProvider.class) 
	public void Tc_01(String name, String url ) throws Throwable {
		// HomePage Action		
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();
		OrganizationPage orgObj = new OrganizationPage(driver);
		orgObj.getOrgBtn().click();

		String Org_name = name + jlib.getRandomNumber();
		CreateNewOrganizationPage createNewOrganization = new CreateNewOrganizationPage(driver);
		createNewOrganization.verifygetOrgName(Org_name);
		createNewOrganization.getOrgSaveBtn().click();
//		CreateNewOrganizationPage createNewOrganization = new CreateNewOrganizationPage(driver);
//		createNewOrganization.verifygetOrgName(Org_name);
	}

}
