package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultiTabHandling {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://practice.expandtesting.com/windows");
        String parentWindow = driver.getWindowHandle(); // Current tab ID
        driver.findElement(By.linkText("Click Here")).click();
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(parentWindow)) {
                driver.switchTo().window(handle);
                break;
            }
        }

        Thread.sleep(2000);
        driver.close();
        driver.switchTo().window(parentWindow);
        Thread.sleep(2000);
        driver.quit();
    }
}
