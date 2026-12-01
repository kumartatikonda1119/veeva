package com.veeva.Seesion01;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static java.lang.Thread.sleep;

public class Task1 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.chitram.dev/");
        Thread.sleep(3000);
//        WebElement x = driver.findElement(By.linkText("Search"));
        driver.findElement(By.linkText("Sign In")).click();
        driver.findElement(By.xpath("//input[@type='email']")).sendKeys("kumartatikonda1119@gmail.com");
        driver.findElement(By.xpath("//input[@type='password']")).sendKeys("kumar");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

//        Thread.sleep(5000);
        Thread.sleep(5000);
        driver.quit();
    }
}
