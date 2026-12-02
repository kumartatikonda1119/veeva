package Tests;
import Pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {
    public static void main(String[] args) throws InterruptedException {
        String username = System.getenv("MAYA_USERNAME");
        String password = System.getenv("MAYA_PASSWORD");
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalStateException("Set MAYA_USERNAME before running this test.");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalStateException("Set MAYA_PASSWORD before running this test.");
        }

        WebDriver driver = new ChromeDriver();
        driver.get("https://maya.adityauniversity.in/sign-in");
        LoginPage p = new LoginPage(driver);
        p.login(username, password);
        driver.quit();
    }
}
