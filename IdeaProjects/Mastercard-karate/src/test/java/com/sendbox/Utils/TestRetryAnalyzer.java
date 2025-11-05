package com.sendbox.Utils;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/**
 * Defines the retry logic for failed test cases.
 */
public class TestRetryAnalyzer implements IRetryAnalyzer {

    private int retryCount = 0;
    private static final int maxRetryCount = 2; // You can configure this

    @Override
    public boolean retry(ITestResult result) {
        if (retryCount < maxRetryCount) {
            retryCount++;
            System.out.println("Retrying test: " + result.getName() + " | Attempt: " + retryCount);
            return true;
        }
        return false;
    }
}