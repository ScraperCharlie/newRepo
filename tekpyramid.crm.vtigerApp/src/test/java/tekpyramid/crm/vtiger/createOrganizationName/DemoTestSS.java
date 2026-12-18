package tekpyramid.crm.vtiger.createOrganizationName;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DemoTestSS {

	@Test
	public void screenShot() throws IOException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/webhp?hl=en&sa=X&sqi=2&ved=2ahUKEwj92rmijNWYAxVb4zgGHWTKN3IQPHoECAcQBA");
		TakesScreenshot ts = (TakesScreenshot) driver;
		File srcFile = ts.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(srcFile, new File("./screenshot/googleTest.png"));
	}
}
