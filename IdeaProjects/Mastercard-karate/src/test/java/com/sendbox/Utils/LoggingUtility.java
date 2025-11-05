package com.sendbox.Utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoggingUtility {
    private static final Logger logger = LoggerFactory.getLogger(LoggingUtility.class);

    public static void info(String message) {
        logger.info(message);
    }

    public static void error(String message, Throwable t) {
        logger.error(message, t);
    }

    public static void debug(String message) {
        logger.debug(message);
    }
}
