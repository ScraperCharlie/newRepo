import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class invocationcount {

	@Test(invocationCount = 5 , threadPoolSize = 7)
	public void m1() {
		WebDriver driver = new ChromeDriver();
		driver.quit();
	}
	
}
