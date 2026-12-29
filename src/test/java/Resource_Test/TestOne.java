package Resource_Test;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import Resources.Base;

public class TestOne extends Base {

	public WebDriver driver;
	@Test
	public void Testone() throws IOException, InterruptedException {
		System.out.println("Test One");
		System.out.println("This is automation Testing");
		driver = initializeDriver();
		driver.get("https://tutorialsninja.com/demo/");
		
		Thread.sleep(2000);
		driver.close();
	}
}
