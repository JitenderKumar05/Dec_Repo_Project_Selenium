
package Resource_Test;

import java.io.IOException;
import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Page_Object.Account_Page;
import Page_Object.Landing_Page;
import Page_Object.Login_Page;
import Resources.Base;

public class Login_Test extends Base {

	WebDriver driver;
    Logger log;

    @Test(dataProvider = "getLoginData")
    public void login(String email, String password, String expectedStatus)
            throws IOException {

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        Landing_Page landing = new Landing_Page(driver);

        wait.until(ExpectedConditions.elementToBeClickable(
            landing.myAccountDropDown()
        )).click();

        log.debug("Clicked on My Account Dropdown");

        wait.until(ExpectedConditions.elementToBeClickable(
            landing.Loginbtn()
        )).click();

        log.debug("Clicked on Login option");

        Login_Page login = new Login_Page(driver);

        wait.until(ExpectedConditions.visibilityOf(
            login.username()
        )).sendKeys(email);

        log.debug("Email is entered");

        login.password().sendKeys(password);

        log.debug("Password is entered");

        login.Loginbutton().click();

        log.debug("Clicked on Login button");

        Account_Page acc = new Account_Page(driver);

        String actualResult = "Failed";

        try {

            wait.until(ExpectedConditions.visibilityOf(
                acc.text()
            ));

            actualResult = "Success";

            log.debug("User got logged in successfully");

        } catch (TimeoutException e) {

            log.debug("User login failed");

        }

        Assert.assertEquals(actualResult, expectedStatus);

        log.info("Login test passed for expected status: " + expectedStatus);
    }

    @BeforeMethod
    public void OpenBrowser() throws IOException {

        log = LogManager.getLogger(Login_Test.class);

        driver = initializeDriver();

        log.debug("Browser got launched");

        driver.get(prop.getProperty("url"));

        log.debug("Navigated to the application URL");
    }

    @AfterMethod(alwaysRun = true)
    public void teardown() {

        if (driver != null) {

            driver.quit();

            log.debug("Browser closed successfully");
        }
    }

    @DataProvider
    public Object[][] getLoginData() {

        Object[][] data = {

            {"kumarjit@gmail.com", "Jit123", "Success"},

            {"Saini@gmail.com", "1212", "Failed"}

        };

        return data;
    }
}
