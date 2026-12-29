package Page_Object;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Account_Page {

	WebDriver driver;

	public Account_Page(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);

	}
	
	@FindBy(linkText="Edit your account information")
	private WebElement text;
	
	public WebElement text() {
		return text;
	}
	
}

