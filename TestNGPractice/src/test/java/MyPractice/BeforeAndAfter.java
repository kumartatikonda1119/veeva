package MyPractice;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

/*
 login
 search
 logout
 login
 adv search
 logout

 */
public class BeforeAndAfter {
    @Test(priority = 1)
    void search() {
        System.out.println("normal search");
    }

    @Test(priority = 2)
    void advSearch() {
        System.out.println("adv search");
    }

    @BeforeTest
    void login() {
        System.out.println("logged in");
    }

    @AfterTest
    void logout() {
        System.out.println("logged out");
    }
}
