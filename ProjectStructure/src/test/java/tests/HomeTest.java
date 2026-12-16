package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.HomePage;

public class HomeTest extends BaseTest {

    @Test(groups = "smoke")
    public void verifyHomePageUIElements() {
        HomePage homePage = new HomePage(driver);
        SoftAssert softAssert = new SoftAssert();

        softAssert.assertTrue(homePage.isNavbarLoaded(), "Navbar or logo should be visible");
        softAssert.assertTrue(homePage.isHeroSectionLoaded(), "Hero heading or subheading should be visible");
        softAssert.assertTrue(homePage.getHeroHeadingText().toLowerCase().contains("chitram"),
                "Hero heading should mention Chitram");

        softAssert.assertAll();
    }

    @Test(groups = "smoke")
    public void verifyExploreCinemaCTA() {
        HomePage homePage = new HomePage(driver);
        homePage.clickExploreCinema();

        Assert.assertTrue(homePage.isUrlContaining("/explore"), "Should navigate to /explore");
    }

    @Test(groups = "smoke")
    public void verifyNavbarNavigation() {
        HomePage homePage = new HomePage(driver);
        homePage.clickNavLink("Search");
        Assert.assertTrue(homePage.isUrlContaining("/search"), "Should navigate to /search");
        homePage.clickNavLink("Explore");
        Assert.assertTrue(homePage.isUrlContaining("/explore"), "Should navigate to /explore");
        homePage.clickNavLink("Recommend");
        Assert.assertTrue(homePage.isUrlContaining("/recommend"), "Should navigate to /recommend");
        homePage.clickNavLink("Community");
        Assert.assertTrue(homePage.isUrlContaining("/community"), "Should navigate to /community");
        homePage.clickNavLink("Sign In");
        Assert.assertTrue(homePage.isUrlContaining("/login"), "Should navigate to /login");
    }
}