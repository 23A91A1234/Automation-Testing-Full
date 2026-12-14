package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.ITestContext;

public class TestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        System.out.println("Test execution started");
    }

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("Test Started: "
                + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("Test Passed: "
                + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("Test Failed: "
                + result.getName());

        System.out.println("Failure Reason: "
                + result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("Test Skipped: "
                + result.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("Test execution completed");

        System.out.println("Passed: "
                + context.getPassedTests().size());

        System.out.println("Failed: "
                + context.getFailedTests().size());

        System.out.println("Skipped: "
                + context.getSkippedTests().size());
    }
}