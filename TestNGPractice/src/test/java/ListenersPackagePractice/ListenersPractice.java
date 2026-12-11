package ListenersPackagePractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.time.Duration;

@Listeners(ListenersPackagePractice.MyListener.class)
public class ListenersPractice {
    WebDriver driver;

    @BeforeClass
    void setup() throws InterruptedException {
        driver = new ChromeDriver();
        driver.get("https://chitram.dev");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        Thread.sleep(5000);
    }

    @Test
    void LogoTest() throws InterruptedException {
        boolean logo = driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
        Thread.sleep(4000);
        Assert.assertEquals(logo, true);
    }

    @Test
    void UrlTest() {
        Assert.assertEquals(driver.getCurrentUrl(), "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @AfterClass
    void stopEverything() {
        driver.close();
    }
}
