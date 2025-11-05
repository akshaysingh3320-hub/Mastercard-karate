package com.sendbox.tests;

import org.testng.annotations.Test;

public class RetryTest {


    @Test(retryAnalyzer = com.sendbox.Utils.TestRetryAnalyzer.class)
    public void testExample() {
        System.out.println("Running testExample...");
        assert true; // force failure to see retry
    }
}
