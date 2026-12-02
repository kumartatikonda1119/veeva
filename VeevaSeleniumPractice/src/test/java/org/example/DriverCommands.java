package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverCommands {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");
//        Thread.sleep(3000);
//        driver.navigate().to("https://github.com/kumartatikonda1119");
//        driver.navigate().back();
//        Thread.sleep(2000);
//        driver.navigate().forward();
//        Thread.sleep(2000);
//        driver.navigate().refresh();
        try{

            WebElement searchBox = driver.findElement(By.id("ti6dpd"));
            searchBox.sendKeys("Selenium 4");
            searchBox.submit();
            Thread.sleep(2000);
            searchBox.clear();
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }
        finally {
            driver.quit();
        }

    }

}
