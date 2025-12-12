package base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ExtentManager;
import utils.ScreenshotUtil;

import java.lang.reflect.Method;

public class BaseTest {

    protected Playwright playwright;
    protected Browser browser;
    protected Page page;
    protected ExtentReports extentReports;
    protected ExtentTest test;

    @BeforeMethod
    public void setUp(Method method){
        extentReports = ExtentManager.getInstance();
        test = extentReports.createTest(method.getName());
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
        page = browser.newPage();
        page.setDefaultTimeout(10000);
    }

    @AfterMethod
    public void tearDown(ITestResult result){
        if(result.getStatus() == ITestResult.FAILURE) {
            test.fail(result.getThrowable());
            String screenshotPath = ScreenshotUtil.takeScreenshot(page, result.getName());

            test.addScreenCaptureFromPath(screenshotPath, "screenshot");
        }
        else if(result.getStatus() == ITestResult.SUCCESS)
            test.pass("Test Passed");
        else
            test.skip("Test skipped");
        extentReports.flush();
        if(browser != null) browser.close();
        if(playwright != null) playwright.close();
    }
}
