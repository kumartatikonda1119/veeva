package Grouping;

import org.testng.annotations.Test;

public class signUpClass {
    @Test(groups = {"sanity", "regression"})
    void payinRupees() {
        System.out.println("paid in rupees functional testing");
    }

     @Test(groups = {"sanity", "regression"})
    void payinDollars() {
        System.out.println("paid in dollars functional testing");
    }
}
