package Resource_Test;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import Resources.Base;

public class TestThree extends Base{

	public WebDriver driver;
	@Test
	public void Testthree() throws IOException, InterruptedException {
		System.out.println("Test One");
		driver = initializeDriver();
		driver.get("https://tutorialsninja.com/demo/");
		
		Assert.assertTrue(false);
		Thread.sleep(2000);
		
	}
	
	@AfterMethod
	public void CloseBrowser() {
		driver.close();
	}
}
