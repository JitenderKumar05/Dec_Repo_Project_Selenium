package Listerners;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import Resources.Base;
import Utilities.Extents_Reports;

public class listeners extends Base implements ITestListener {

    WebDriver driver;

    Extents_Reports extentReport = new Extents_Reports();
    ExtentReports extent = extentReport.getExtentReport();
    ThreadLocal<ExtentTest> extentTestThread = new  ThreadLocal<ExtentTest>();

    ExtentTest extentTest;

    @Override
    public void onTestStart(ITestResult result) {

        String testName = result.getName();
        extentTest = extent.createTest(testName + " Executed Started");
        extentTestThread.set(extentTest);

    }

    @Override
    public void onTestSuccess(ITestResult result) {

        String testName = result.getName();

       // extentTest.log(Status.PASS, testName + " got passed");
        extentTestThread.get().log(Status.PASS, testName + " got passed");

    }

    @Override
    public void onTestFailure(ITestResult result) {

        String testName = result.getName();

       // extentTest.log(Status.FAIL, testName + " got failed");
        extentTestThread.get().log(Status.FAIL, testName + " got failed");

        driver = null;

        try {
            driver = (WebDriver) result.getTestClass().getRealClass()
                    .getDeclaredField("driver").get(result.getInstance());

        } catch (IllegalArgumentException | IllegalAccessException | NoSuchFieldException
                | SecurityException e1) {

            e1.printStackTrace();
        }

        try {
           String ScreenshotFilePath =  takeScreenshot(testName, driver);
           extentTestThread.get().addScreenCaptureFromPath(ScreenshotFilePath,testName);
           
        } catch (IOException e) {

            e.printStackTrace();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

    }

    @Override
    public void onTestFailedWithTimeout(ITestResult result) {

    }

    @Override
    public void onStart(ITestContext context) {

    }

    @Override
    public void onFinish(ITestContext context) {

        extent.flush();

    }
}