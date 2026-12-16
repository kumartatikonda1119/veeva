package chitramTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class linkTest {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://chitram.dev");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        final By exploreCinemaButton = By.linkText("Explore Cinema");
        final By joinTheJourneyButton = By.linkText("Join the Journey");
        final By themeToggleButton = By.xpath("//button[@aria-label='Toggle theme']");
        driver.findElement(exploreCinemaButton).click();
        Thread.sleep(3000);
        driver.quit();
    }
}
