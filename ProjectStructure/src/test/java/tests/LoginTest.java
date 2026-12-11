package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest {
    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        loginPage = new LoginPage(driver);
        loginPage.open();
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void validCredentialsShouldOpenProductsPage() {
        loginPage.login("standard_user", "secret_sauce");

        Assert.assertEquals(loginPage.getPageTitle(), "Products");
    }

    @Test
    public void invalidUsernameShouldShowErrorMessage() {
        loginPage.login("unknown_user", "secret_sauce");

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Epic sadface: Username and password do not match any user in this service"
        );
    }

    @Test
    public void invalidPasswordShouldShowErrorMessage() {
        loginPage.login("standard_user", "wrong_password");

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Epic sadface: Username and password do not match any user in this service"
        );
    }

    @Test
    public void lockedOutUserShouldSeeErrorMessage() {
        loginPage.login("locked_out_user", "secret_sauce");

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Epic sadface: Sorry, this user has been locked out."
        );
    }

    @Test
    public void emptyUsernameShouldShowErrorMessage() {
        loginPage.login("", "secret_sauce");

        Assert.assertEquals(loginPage.getErrorMessage(), "Epic sadface: Username is required");
    }

    @Test
    public void emptyPasswordShouldShowErrorMessage() {
        loginPage.login("standard_user", "");

        Assert.assertEquals(loginPage.getErrorMessage(), "Epic sadface: Password is required");
    }
}
