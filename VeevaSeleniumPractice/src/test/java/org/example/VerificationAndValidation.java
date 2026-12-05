package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerificationAndValidation {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://maya.adityauniversity.in/sign-in");
        JavascriptExecutor c = (JavascriptExecutor) driver;
        c.executeScript("window.scrollBy(0,200)");
        WebElement emailBox = driver.findElement(By.name("roll_no"));
        System.out.println(emailBox.isDisplayed());
        System.out.println(emailBox.isEnabled());
        System.out.println(driver.getCurrentUrl());
        driver.quit();
    }
}
