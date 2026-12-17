package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By emailInput = By.xpath("//input[@placeholder='you@example.com']");
    private final By passwordInput = By.xpath("//input[@placeholder='••••••••']");
    private final By signInButton = By.xpath("//button[normalize-space()='Sign In']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void open(String baseUrl) {
        driver.get(baseUrl + "/login");
    }

    public void login(String email, String password) {
        type(emailInput, email);
        type(passwordInput, password);
        click(signInButton);
    }


    public boolean isRedirectedAfterLogin() {
        return waitUtils.waitForUrlNotContains("/login");
    }

    public boolean isOnLoginPage() {
        return waitUtils.waitForUrlContains("/login");
    }
}