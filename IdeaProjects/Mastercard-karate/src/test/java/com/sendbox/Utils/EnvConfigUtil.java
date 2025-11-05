package com.sendbox.Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Utility class to load environment-specific configuration properties.
 */
public class EnvConfigUtil {

    private static final Properties properties = new Properties();

    /**
     * Loads configuration properties based on the environment name.
     * @param env Environment name (e.g., "dev", "qa", "prod")
     */
    public static void loadConfig(String env) {
        String configFilePath = "src/test/resources/config/" + env + ".properties";
        try (FileInputStream fis = new FileInputStream(configFilePath)) {
            properties.load(fis);
            System.out.println("✅ Loaded config for environment: " + env);
        } catch (IOException e) {
            System.err.println("❌ Failed to load config file: " + configFilePath);
            e.printStackTrace();
        }
    }

    /**
     * Gets a property value by key.
     * @param key Property key
     * @return Property value or null if not found
     */
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    /**
     * Gets all loaded properties.
     * @return Properties object
     */
    public static Properties getAllProperties() {
        return properties;
    }
}