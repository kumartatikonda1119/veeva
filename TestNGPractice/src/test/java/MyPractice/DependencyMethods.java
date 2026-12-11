package MyPractice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependencyMethods {
    @Test(priority = 1)
    void openapp() {
        Assert.assertTrue(true);
        System.out.println("app opened");
    }

    @Test(dependsOnMethods = {"openapp"}, priority = 2)
    void login() {
        Assert.assertTrue(false);
        System.out.println("logged in");
    }

    @Test(dependsOnMethods = {"login"}, priority = 3)
    void search() {
        Assert.assertTrue(true);
        System.out.println("search");
    }

    @Test(dependsOnMethods = {"login"}, priority = 4)
    void advSearch() {
        Assert.assertTrue(true);
        System.out.println("adv search");
    }

    @Test(dependsOnMethods = {"login"}, priority = 5)
    void logout() {
        Assert.assertTrue(true);
        System.out.println("loggedout");
    }
}
