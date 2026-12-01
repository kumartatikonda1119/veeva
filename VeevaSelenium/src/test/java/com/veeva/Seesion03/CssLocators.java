package com.veeva.Seesion03;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//lets talk about css locators example
public class CssLocators {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://practice.expandtesting.com/login");

        // 1. ID Selector
        WebElement x =  driver.findElement(By.cssSelector("#username"));
        Thread.sleep(3000);
        x.sendKeys("kumar");
        Thread.sleep(2000);
        // 2. Class Selector
//        driver.findElement(By.cssSelector(".user"));
        driver.quit();
//
//        // 3. Tag Selector
//        driver.findElement(By.cssSelector("input"));

    }
}
