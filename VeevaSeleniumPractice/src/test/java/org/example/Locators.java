package org.example;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

class Locators{
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://chitram.dev");
        driver.manage().window().maximize();
//        1.ID
//        2.Name
//        3.ClassName
//        4.TagName
//        5.LinkText
//        6.PartialLinkText
//        7.cssSelector
//        8.xpath



//        By.id("username") — Best choice; unique on the page.
//
//        By.name("email") — Good for form inputs.
//
//        By.className("btn") - directly we can use class

//        By.tagName("input") — Often match multiple elements.

//        By.linkText("Login") / By.partialLinkText("Log") — Only for <a> tags.

//        By.cssSelector(...) — Fast, clean, native to browsers.
//
//        By.xpath(...) — Powerful (can traverse up the DOM), slightly slower.
//
//

//        List<WebElement> products = driver.findElements(By.tagName("div"));
//
//        System.out.println("Total products: " + products.size());
//
//        for (WebElement product : products) {
//            System.out.println(product.getText());
//        }
//        driver.findElement(By.id(""));
//        driver.findElement(By.name(""));
//        driver.findElement(By.className(""));
//        driver.findElement(By.tagName(""));
//        driver.findElement(By.linkText(""));
//        driver.findElement(By.partialLinkText("Xpath and Css")).click();
//        driver.findElement(By.cssSelector(""));
        driver.findElement(By.xpath("//a[normalize-space()='Sign In']")).click();
        Thread.sleep(3000);
        driver.quit();


    }
}