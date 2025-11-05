package com.sendbox.tests;

import com.sendbox.Utils.LoggingUtility;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;


public class BaseTestNGTest {

    @BeforeClass
    public void setUp() {
        LoggingUtility.info("Initializing test setup...");
        // Load environment configs, DB setup, etc.
    }

    @AfterClass
    public void tearDown() {
        LoggingUtility.info("Cleaning up after tests...");
        // Close DB connections, flush reports, etc.
    }
}