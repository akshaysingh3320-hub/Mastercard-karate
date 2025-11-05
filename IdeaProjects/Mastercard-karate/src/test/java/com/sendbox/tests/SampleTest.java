package com.sendbox.tests;

import com.sendbox.Utils.AssertionHelper;
import com.sendbox.Utils.ExcelUtility;
import com.sendbox.Utils.LoggingUtility;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

public class SampleTest extends BaseTestNGTest {

    @Test
    public void testReadExcelAndAssertData() {
        try {
            String filePath = "src/test/resources/testdata/sample.xlsx";
            String sheetName = "LoginData";

            List<Map<String, String>> testData = ExcelUtility.readExcel(filePath, sheetName);
            LoggingUtility.info("Test data loaded: " + testData);

            for (Map<String, String> row : testData) {
                String username = row.get("Username");
                String password = row.get("Password");

                // Simulate a login check (replace with actual Karate call or DB check)
                boolean loginSuccess = username.equals("admin") && password.equals("admin123");

                AssertionHelper.assertTrue(loginSuccess, "Login should succeed for valid credentials");
            }

        } catch (Exception e) {
            LoggingUtility.error("Error during test execution", e);
            AssertionHelper.assertTrue(false, "Test failed due to exception");
        }
    }
}