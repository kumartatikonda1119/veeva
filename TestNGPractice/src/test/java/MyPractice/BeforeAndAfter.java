package MyPractice;

import org.testng.annotations.*;

/*
 login
 search
 logout
 login
 adv search
 logout

 */
public class BeforeAndAfter {
    //    @Test(priority = 1)
//    void search() {
//        System.out.println("normal search");
//    }
//
//    @Test(priority = 2)
//    void advSearch() {
//        System.out.println("adv search");
//    }
//
//    @BeforeTest
//    void login() {
//        System.out.println("logged in");
//    }
//
//    @AfterTest
//    void logout() {
//        System.out.println("logged out");
//    }
    @BeforeSuite
    void beforeSuite() {
        System.out.println("before suite");
    }

    @BeforeTest
    void beforeTest() {
        System.out.println("this is before test");
    }

    @BeforeClass
    void beforeClass() {
        System.out.println("before class");
    }

    @BeforeMethod
    void beforeMethod() {
        System.out.println("before method");
    }

    @AfterSuite
    void afterSuite() {
        System.out.println("after suite");
    }

    @AfterTest
    void afterTest() {
        System.out.println("this is after test");
    }

    @AfterClass
    void afterClass() {
        System.out.println("after class");
    }

    @AfterMethod
    void afterMethod() {
        System.out.println("after method");
    }

    @Test
    void test1() {
        System.out.println("this is test 1");
    }

    @Test
    void test2() {
        System.out.println("this is test 2");
    }


}
