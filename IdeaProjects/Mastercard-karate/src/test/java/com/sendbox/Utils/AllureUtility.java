package com.sendbox.Utils;
import io.qameta.allure.Allure;

import java.io.ByteArrayInputStream;

/**
 * Utility class for integrating Karate logs or custom content with Allure reports.
 */
public class AllureUtility {

    /**
     * Attaches plain text content to the Allure report.
     * @param name Name of the attachment (e.g., "Request Payload", "Response Body")
     * @param content The actual content to attach
     */
    public static void attachText(String name, String content) {
        Allure.addAttachment(name, new ByteArrayInputStream(content.getBytes()));
    }

    /**
     * Attaches HTML content to the Allure report.
     * @param name Name of the attachment
     * @param htmlContent HTML string
     */
    public static void attachHtml(String name, String htmlContent) {
        Allure.addAttachment(name, "text/html", htmlContent, ".html");
    }

    /**
     * Attaches JSON content to the Allure report.
     * @param name Name of the attachment
     * @param jsonContent JSON string
     */
    public static void attachJson(String name, String jsonContent) {
        Allure.addAttachment(name, "application/json", jsonContent, ".json");
    }
}