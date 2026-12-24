package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.After;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HomeSteps {
    WebDriver driver;
    @Given("browser Initialized")
    public void browser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }
    @When("navigated to website")
    public void enterURL() {
        driver.get("https://chitram.dev");
    }
    @Then("we will get title")
    public void getTitle() {
        System.out.println(driver.getTitle());
    }

    @After
    public void teardown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

}
