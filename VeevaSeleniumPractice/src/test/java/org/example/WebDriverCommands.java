package org.example;

import org.junit.experimental.theories.Theories;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WebDriverCommands {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://chitram.dev");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement searchBox = driver.findElement(By.linkText("Search"));
        searchBox.click();
        WebElement searched = driver.findElement(By.xpath("//input[@class='w-full pl-12 pr-4 py-3 sm:py-4 rounded-2xl bg-secondary/50 border border-border text-foreground text-base placeholder:text-muted-foreground focus:outline-none focus:ring-2 focus:ring-primary/50 focus:border-primary transition-all']"));
        searched.sendKeys("rebel", Keys.ENTER);
        Thread.sleep(5000);
        searched.clear();
        searched.click();
        searched.sendKeys("gabbar singh", Keys.ENTER);
        Thread.sleep(5000);

        driver.quit();





        // we have two types of web driver commands navigation and element interaction
        // navigation - driver.navigate().back()
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        driver.navigate().refresh();
//        driver.navigate().to("https://www.chitram.dev");
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
//        driver.navigate().back();
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
//        driver.navigate().forward();
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
//        driver.quit();

        // next the element interaction commands
        //.click() .clear() .sendKeys() .submit()
//        WebElement element = driver.findElement(By.name("input-number"));
//        WebElement element1 = driver.findElement(By.name("input-text"));
//        WebElement element2 = driver.findElement(By.name("input-password"));
//        element.sendKeys("1");
//        element1.sendKeys("kumar");
//        element2.sendKeys("kumarr.me");
//        WebElement clearBtn = driver.findElement(By.xpath("//button[text()='Clear Inputs']"));
//        WebElement DisplayBtn = driver.findElement(By.xpath("//button[text()='Display Inputs']"));
//        Thread.sleep(2000);
//        DisplayBtn.click();
//        Thread.sleep(2000);
//        clearBtn.click();
//        Thread.sleep(3000);
//        driver.quit();


    }

}
