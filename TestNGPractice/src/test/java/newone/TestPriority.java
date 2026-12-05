package newone;

import org.testng.annotations.Test;

public class TestPriority {
    @Test(priority = 1)
    public void openBrowser() {
        System.out.println("1. Open browser");
    }

    @Test(priority = 2)
    public void login() {
        System.out.println("2. Login");
    }

    @Test(priority = 3)
    public void searchCourse() {
        System.out.println("3. Search course");
    }

    @Test(priority = 4)
    public void logout() {
        System.out.println("4. Logout");
    }
}





