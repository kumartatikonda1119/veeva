package Parameterization;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

public class DataProvidersPractice {
    WebDriver driver;

    @BeforeClass
    void setup() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test(dataProvider = "dp")
    void login(String mail, String pwd) throws InterruptedException {
        driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
        driver.manage().window().maximize();
        driver.findElement(By.name("email")).sendKeys(mail);
        driver.findElement(By.name("password")).sendKeys(pwd);
        driver.findElement(By.xpath("//*[@class='btn btn-primary' and @value='Login']")).click();
        Thread.sleep(3000);
        if (driver.findElement(By.linkText("Edit your account information")).isDisplayed()) {
            Assert.assertTrue(true);
        } else {
            Assert.assertTrue(false);
        }

    }

    @DataProvider(name = "dp")
    Object[][] loginData() {
        Object data[][] = {
                {"abc@gmail.com", "test123"},
                {"xyz@gmail.com", "test012"},
                {"john@gmail.com", "test@123"},
                {"kumartatikonda1119@gmail.com", "Test123!@#"},
                {"johncanedy@gmail.com", "test"},
        };
        return data;
    }

    @AfterClass
    void tearDown() {
        driver.close();
    }

}


