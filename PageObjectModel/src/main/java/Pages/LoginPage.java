package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }
    By userName =  By.name("roll_no");
    By Password = By.name("password");
    By Button = By.xpath("//button[@type='submit']");
    public void login(String username, String password) throws InterruptedException {
        driver.findElement(userName).sendKeys(username);
        driver.findElement(Password).sendKeys(password);
        JavascriptExecutor js = (JavascriptExecutor)  driver;
        js.executeScript("window.scrollBy(0, 300)");
        Thread.sleep(2000);
        driver.findElement(Button).click();
        Thread.sleep(2000);

    }
}
