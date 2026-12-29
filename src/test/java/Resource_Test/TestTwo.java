package Resource_Test;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import Resources.Base;

public class TestTwo extends Base {

	public WebDriver driver;
	@Test
	public void Testtwo() throws IOException, InterruptedException {
		System.out.println("Test One");
		driver = initializeDriver();
		driver.get("https://tutorialsninja.com/demo/");
		
		Thread.sleep(2000);
		driver.close();
		
	}
}
