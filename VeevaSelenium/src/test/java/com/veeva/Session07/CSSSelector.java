package com.veeva.Session07;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSSelector {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://signup.ebay.com/pa/crte?ru=https%3A%2F%2Fwww.ebay.com%2F");

        //Lets fill the deatils using locators - specially using CSS Selector
        driver.findElement(By.cssSelector("#businessName"));
        driver.findElement(By.cssSelector("#businessEmail"));
        driver.findElement(By.cssSelector("#bizPassword"));
        driver.findElement(By.cssSelector("#bizOnlyToBuy")).click();


    }
}
