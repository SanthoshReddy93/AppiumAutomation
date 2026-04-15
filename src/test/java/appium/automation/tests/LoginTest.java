package appium.automation.tests;
import java.net.MalformedURLException;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.appium.automation.base.BaseTest;
import com.appium.automation.pages.LoginPage;

public class LoginTest extends BaseTest {
    LoginPage loginPage;

    @BeforeClass
    public void prepare() throws MalformedURLException {
        setup();
        loginPage = new LoginPage(driver);
    }

    @Test
    public void validLoginTest() {
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        
        // Assertion logic here
     //   Assert.assertTrue(someElement.isDisplayed());
    }

    @AfterClass
    public void end() {
        tearDown();
    }
}