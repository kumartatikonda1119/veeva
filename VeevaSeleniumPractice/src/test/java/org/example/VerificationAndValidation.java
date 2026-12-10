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
        driver.get("https://practice.expandtesting.com/checkboxes");
        JavascriptExecutor c = (JavascriptExecutor) driver;
        c.executeScript("window.scrollBy(0,200)");
//        WebElement emailBox = driver.findElement(By.name("roll_no"));
//        System.out.println(emailBox.isDisplayed());
//        System.out.println(emailBox.isEnabled());
//        System.out.println(driver.getCurrentUrl());
        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
//        System.out.println(driver.getPageSource());
        WebElement checkbox = driver.findElement(By.id("checkbox1"));
        WebElement checkbox1 = driver.findElement(By.id("checkbox2"));
        System.out.println(checkbox.isSelected());

        driver.quit();
    }
}
