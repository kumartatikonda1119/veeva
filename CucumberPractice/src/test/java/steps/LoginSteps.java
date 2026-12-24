package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.After;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class LoginSteps {
    WebDriver driver;
    @Given("i will load the url of the loginpage of website")
    public void loadPage() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://chitram.dev/login");
        driver.manage().window().maximize();
    }
    @When("i will login through fields with {string} and {string}")
    public void fillFields(String username, String password) throws InterruptedException {
        driver.findElement(By.xpath("//input[@placeholder='you@example.com']")).sendKeys(username);
        driver.findElement(By.xpath("//input[@placeholder='••••••••']")).sendKeys(password);
        driver.findElement(By.xpath("//button[normalize-space()='Sign In']")).click();
        Thread.sleep(2000);
        boolean logoutbutton = driver.findElement(By.xpath("//button[@class='hidden md:inline-flex items-center gap-2 px-4 py-2 text-sm font-medium bg-secondary text-secondary-foreground rounded-lg hover:bg-muted transition-colors']")).isDisplayed();
        Assert.assertTrue(logoutbutton);
    }
    @After
    public void teardown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

}
