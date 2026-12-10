package MyPractice;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AssertionsPractice {
    //    @Test
//    void compareName() {
//        String expected = "kumar";
//        String actual = "kumar";
//        Assert.assertEquals(expected, actual);
//    }
    // there are two types of assertions they are soft and hard assertions.
    //
    @Test
    void HardAssertion() {
        String expected = "kumar";
        String actual = "kumar";
        Assert.assertEquals(expected, actual);
        // this is mean by hard assertion, we need to assert statement in the last line of the method or else the statements after assertions, if assertion fails then will not be executed
        System.out.println("hello from hard assertion passing method");
    }

    @Test
    void HardAssertion2() {
        String expected = "kumar";
        String actual = "Kumar";
        Assert.assertEquals(expected, actual);
        System.out.println("hello from hard assertion fail method");
    }

    @Test
    void SoftAssertions() {
        String expected = "kumar";
        String actual = "Kumar";
        SoftAssert assertPractice = new SoftAssert();
        assertPractice.assertEquals(expected, actual);
        System.out.println("hello from soft assertion fail method");
    }

    @Test
    void SoftAssertions2() {
        String expected = "kumar";
        String actual = "kumar";
        SoftAssert assertPractice = new SoftAssert();
        assertPractice.assertEquals(expected, actual);
        System.out.println("hello from soft assertion pass method");
    }
}
