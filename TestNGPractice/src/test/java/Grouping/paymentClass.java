package Grouping;

import org.testng.annotations.Test;

public class paymentClass {
    @Test(groups = {"regression"})
    void signupBymail() {
        System.out.println("sign up by mail regression");
    }

    @Test(groups = {"regression"})
    void signupByTwitter() {
        System.out.println("sign up by twitter regression");
    }

    @Test(groups = {"regression"})
    void signupByfb() {
        System.out.println("sign up by fb regression");
    }
}
