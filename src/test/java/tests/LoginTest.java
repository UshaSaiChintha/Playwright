package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void loginTest() {
        LoginPage loginPage = new LoginPage(page);
        HomePage homePage = new HomePage(page);
        test.info("Navigating to login page");
        loginPage.navigate();
        test.info("Entering username and password");
        loginPage.login("Admin", "admin123");
        test.info("Asserting on dashboard name");
        String heading = homePage.getDashboardText();
        Assert.assertEquals(heading.trim(), "Dashboard", "Wrong page loaded");
        test.info("All steps done");
    }

    @Test
    public void skippingTest(){
        test.skip("Skipping this test");
        throw new SkipException("Skipping this test");
    }

//    @Test
//    public void failingTest(){
//        LoginPage loginPage = new LoginPage(page);
//        HomePage homePage = new HomePage(page);
//        test.info("Navigating to login page");
//        loginPage.navigate();
//        test.info("Entering username and password");
//        loginPage.login("Wrong", "Invalid");
//        test.info("Asserting on dashboard name");
//        String heading = homePage.getDashboardText();
//        Assert.assertEquals(heading.trim(), "Dashboard", "Wrong page loaded");
//        test.info("All steps done");
//    }

    // mvn clean test -
    // cleans previous build results
    // compiles and runs all @Test classes in src/test/java

    // mvn -Dtest=LoginTest test
    // runs @Test tagged tests in specific class test file

    // mvn -Dtest=LoginTest#loginTest test
    // runs specified @Test tagged test in specific class test file

    // mvn clean test -DsuiteXmlFile=testng.xml
    // runs tests specified in testng.xml file
}
