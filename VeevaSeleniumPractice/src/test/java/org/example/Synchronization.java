package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Synchronization {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://github.com/kumartatikonda1119");
        driver.findElement(By.linkText("Repositories")).click();
        Thread.sleep(2000);
        driver.quit();
    }
}
