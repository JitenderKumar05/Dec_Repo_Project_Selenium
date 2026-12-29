package stepdefinitions;

import java.io.IOException;
import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Page_Object.Account_Page;
import Page_Object.Landing_Page;
import Page_Object.Login_Page;
import Resources.Base;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class login_Feature extends Base {

    WebDriver driver;
    Logger log = LogManager.getLogger(login_Feature.class);
    WebDriverWait wait;

    Landing_Page landing;
    Login_Page login;
    Account_Page acc;

    @Given("Open any Browser")
    public void open_any_browser() throws IOException {
        driver = initializeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        log.debug("Browser got launched");
    }

    @Given("Navigate to Login page")
    public void navigate_to_login_page() {
        driver.get(prop.getProperty("url"));
        log.debug("Navigated to the application URL");

        landing = new Landing_Page(driver);

        wait.until(ExpectedConditions.elementToBeClickable(
                landing.myAccountDropDown())).click();
        log.debug("Clicked on My Account Dropdown");

        wait.until(ExpectedConditions.elementToBeClickable(
                landing.Loginbtn())).click();
        log.debug("Clicked on Login option");
    }

    @When("User enters username as {string} and password as {string} into the fields")
    public void user_enters_username_and_password(String email, String password) {
        login = new Login_Page(driver);

        wait.until(ExpectedConditions.visibilityOf(
                login.username())).sendKeys(email);
        log.debug("Email is entered");

        login.password().sendKeys(password);
        log.debug("Password is entered");
    }

    @When("User clicks on Login button")
    public void user_clicks_on_login_button() {
        login.Loginbutton().click();
        log.debug("Clicked on Login button");
    }

    @Then("Verify user is able to successfully login")
    public void verify_user_is_able_to_successfully_login() {
        acc = new Account_Page(driver);

        String actualResult = "Failed";

        try {
            wait.until(ExpectedConditions.visibilityOf(acc.text()));
            actualResult = "Success";
            log.debug("User got logged in successfully");
        } catch (TimeoutException e) {
            log.debug("User login failed");
        }

        Assert.assertEquals(actualResult, "Success");
        log.info("Login test passed");
    }

    @After
    public void teardown() {
        if (driver != null) {
            driver.quit();
            log.debug("Browser closed successfully");
        }
    }
}