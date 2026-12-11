package Grouping;

import org.testng.annotations.Test;

public class loginClass {
    @Test(groups = {"sanity"})
    void loginBymail() {
        System.out.println("logged in by mail");
    }

    @Test(groups = {"sanity"})
    void loginByfb() {
        System.out.println("logged in by fb sanity");
    }

    @Test(groups = {"sanity"})
    void loginBytwitter() {
        System.out.println("logged in by twitter sanity");
    }


}
