package Page_Object;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_Page {


    WebDriver driver;

    // Constructor
    public Login_Page(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }
    
	@FindBy(xpath="//input[@id='input-email']")
	private WebElement username;
	
	@FindBy(xpath="//input[@id='input-password']")
	private WebElement password;
	
	@FindBy(xpath="//input[@class='btn btn-primary']")
	private WebElement Loginbutton;
	
	
	public WebElement username() {
		return username;
	}
	
	public WebElement password() {
		return password;
	}
	
	public WebElement Loginbutton() {
		return Loginbutton;
	}
	
}
