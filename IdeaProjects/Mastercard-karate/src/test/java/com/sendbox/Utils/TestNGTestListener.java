package com.sendbox.Utils;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * Listener for logging and reporting test execution events in TestNG.
 */
public class TestNGTestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        LoggingUtility.info("Test started: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        LoggingUtility.info("Test passed: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        LoggingUtility.error("Test failed: " + result.getName(), result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        LoggingUtility.info("Test skipped: " + result.getName());
    }

    @Override
    public void onStart(ITestContext context) {
        LoggingUtility.info("Test suite started: " + context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        LoggingUtility.info("Test suite finished: " + context.getName());
    }
}