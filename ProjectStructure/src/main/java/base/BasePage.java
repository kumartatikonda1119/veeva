package base;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.WaitUtils;

public class BasePage {
    protected WebDriver driver;
    protected WaitUtils waitUtils;
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }
    protected void click(By locator) {
        waitUtils.waitForClickable(locator).click();
    }
    protected void type(By locator, String data) {
        WebElement element = driver.findElement(locator);
        element.clear();
        element.sendKeys(data);
    }
    protected String getText(By locator) {
        return waitUtils.waitForVisible(locator).getText();
    }
    protected boolean isDisplayed(By locator) {
        try {
            return waitUtils.waitForVisible(locator).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

}
