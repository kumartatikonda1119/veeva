package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.time.temporal.ChronoUnit;

public class Synchronization {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        try {

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://github.com/kumartatikonda1119");
        driver.findElement(By.xpath("(//*[@class='kumar'])[1]")).click();
        }
        catch (NoSuchElementException e) {
            System.out.println(e.getMessage());
        }
        finally {
            driver.quit();
        }
//        Thread.sleep(2000);

    }
}
