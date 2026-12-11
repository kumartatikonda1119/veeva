package ListenersPackagePractice;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListener implements ITestListener {
    public void onTestStart(ITestResult result) {
        System.out.println("test is getting started");
    }

    public void onTestSuccess(ITestResult result) {
        System.out.println("test got succeeded");
    }

    public void onTestFailure(ITestResult result) {
        System.out.println("test failed");
    }

    public void onTestSkipped(ITestResult result) {
        System.out.println("test skipped");
    }
}
