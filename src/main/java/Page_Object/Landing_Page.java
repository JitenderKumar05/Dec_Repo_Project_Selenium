package Page_Object;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Landing_Page {

	WebDriver driver;

	public Landing_Page(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[@title='My Account']")
	private WebElement myAccountDropDown;

	public WebElement myAccountDropDown() {
		return myAccountDropDown;
	}
	
	@FindBy(linkText="Login")
	private WebElement Loginbtn;
	
	public WebElement Loginbtn() {
		return Loginbtn;
	}

}
