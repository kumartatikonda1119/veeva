package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
public class ActionsPractice
{
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 500)");
        driver.get("https://practice.expandtesting.com/hovers");
        Actions action = new Actions(driver);
        WebElement img = driver.findElement(By.cssSelector("img[alt='User Avatar'][data-testid='img-user-1']"));
        action.moveToElement(img).perform();
//        action.contextClick(img).perform();
//        Thread.sleep(2000);

        action.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
        Thread.sleep(2000);
        driver.quit();
    }
}
