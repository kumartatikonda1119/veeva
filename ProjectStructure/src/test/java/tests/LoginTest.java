package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utilities.ConfigReader;

public class LoginTest extends BaseTest {

    @Test(groups = "smoke")
    public void verifyValidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(ConfigReader.get("url"));
        loginPage.login(ConfigReader.get("testEmail"), ConfigReader.get("testPassword"));

        Assert.assertTrue(loginPage.isRedirectedAfterLogin(),
                "User should be redirected away from /login after valid login");
    }

    @Test(groups = "regression")
    public void verifyInvalidPasswordLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(ConfigReader.get("url"));
        loginPage.login(ConfigReader.get("testEmail"), "WrongPassword@123");
        Assert.assertTrue(loginPage.isOnLoginPage(),
                "User should remain on /login after failed login");
    }


}