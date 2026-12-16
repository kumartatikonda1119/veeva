package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private final By logoText = By.xpath("//*[@class='text-2xl font-display font-bold text-primary']");
    private final By navbar = By.tagName("nav");
    private final By heroHeading = By.tagName("h1");
    private final By subHeading = By.xpath("//p[@class='text-base sm:text-lg md:text-xl lg:text-2xl font-medium text-foreground/80']");
    private final By exploreCinemaButton = By.linkText("Explore Cinema");
    private final By joinTheJourneyButton = By.linkText("Join the Journey");
    private final By themeToggleButton = By.xpath("//button[@aria-label='Toggle theme']");
    public HomePage(WebDriver driver) {
        super(driver);
    }
    public boolean isNavbarLoaded() {
        return isDisplayed(navbar) && isDisplayed(logoText);
    }

    public boolean isHeroSectionLoaded() {
        return isDisplayed(heroHeading) && isDisplayed(subHeading);
    }

    public String getHeroHeadingText() {
        return getText(heroHeading);
    }

    public void clickNavLink(String linkName) {
        click(By.linkText(linkName));
    }

    public void clickExploreCinema() {
        click(exploreCinemaButton);
    }

    public void clickJoinTheJourney() {
        click(joinTheJourneyButton);
    }

    public void toggleTheme() {
        click(themeToggleButton);
    }

    public boolean isUrlContaining(String path) {
        return waitUtils.waitForUrlContains(path);
    }

}
