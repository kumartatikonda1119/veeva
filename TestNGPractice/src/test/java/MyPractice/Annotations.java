package MyPractice;

import org.testng.annotations.Test;

public class Annotations {
    // by using test ng we should not create any main method, everthing wroks with annotations, so no need of main method
    // every method is void, test ng methods wont return anything
    @Test
    void openapp() {
        System.out.println("opening the app");
    }

    @Test(priority = 2)
    void login() {
        System.out.println("logged into the app");
    }

    @Test(priority = 3)
    void logout() {
        System.out.println("logged out from app");
    }
}
