package tekpyramid.crm.vtiger.GenericUtility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import tekpyramid.crm.vtiger.FileUtility.CommonUtility;
import tekpyramid.crm.vtiger.FileUtility.ExcelUtility;
import tekpyramid.crm.vtiger.JavaUtility.JavaUtility;
import tekpyramid.crm.vtiger.ObjectRepository.LogOut;
import tekpyramid.crm.vtiger.ObjectRepository.LoginPage;
import tekpyramid.crm.vtiger.WebDriverUtility.WebDriverUtility;
import tekpyramid.crm.vtiger.dataProviderUtility.dataProvider;

public class BaseClass {

	// public WebDriver driver ;
	public ExcelUtility elib = new ExcelUtility();
	public CommonUtility property = new CommonUtility();
	public WebDriverUtility wlib = new WebDriverUtility();
	public JavaUtility jlib = new JavaUtility();
	public dataProvider dpUtility = new dataProvider();
	public WebDriver driver;
	public static WebDriver sdriver;

	@BeforeSuite(alwaysRun = true)
	public void dbconfig() {
		System.out.println("DB connected Successfully");
	}

	@Parameters("BROWSER")
	@BeforeClass(alwaysRun = true)
	public void setUp(@Optional String browser) throws Throwable {
		// initialize browser
		// Launching the browser
		System.out.println("------ Launching the Browser -----------");
		String BROWSER = property.getDataFromPropertiesFile("browser");;
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new ChromeDriver();
		}

		wlib.pageMaximize(driver);
		String URL = property.getDataFromPropertiesFile("url");
		driver.get(URL);
		wlib.waitForPageToLoad(driver);
		System.out.println("Launched and Get url SuccessFully");
	}

	@BeforeMethod(alwaysRun = true)
	public void login() throws Exception {
		LoginPage lp = new LoginPage(driver);
		lp.loginToApp("admin", "admin");
		System.out.println("login Successfully");
	}

	@AfterMethod(alwaysRun = true)
	public void logOut() throws InterruptedException {
		LogOut logout = new LogOut(driver);
		Actions act = new Actions(driver);
		Thread.sleep(3000);
		act.moveToElement(logout.getUserLogoutLogo()).perform();
		logout.getSignOutBtn().click();
		System.out.println("Logout Successfully");
	}

	@AfterClass()
	public void closeBrowser() {
		driver.close();
		System.out.println("Browser is closed successfully");
	}

	@AfterSuite(alwaysRun = true)
	public void closeDbConn() {
		System.out.println("Db Disconnect successfully");
	}
}
