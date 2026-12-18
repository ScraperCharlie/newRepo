package tekpyramid.crm.vtiger.dataProviderUtility;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.DataProvider;

public class dataProvider {

	public WebDriver driver;

	@DataProvider
	public Object[][] orgDetails() {
		Object[][] obj = new Object[3][2];
		obj[0][0] = "Tp45";
		obj[0][1] = "https://gemini.google.com/";

		obj[1][0] = "Tp46";
		obj[1][1] = "google.com/webhp?hl=en&sa=X&ved=2ahUKEwjZzIHi-biYAxVxU2wGHUlwOTgQPHoECAcQBA";

		obj[1][0] = "Tp47";
		obj[1][1] = "google.com/webhp?hl=en&sa=X&ved=2ahUKEwjZzIHi-biYAxVxU2wGHUlwOTgQPHoECAcQBA";

		return obj;

	}
}