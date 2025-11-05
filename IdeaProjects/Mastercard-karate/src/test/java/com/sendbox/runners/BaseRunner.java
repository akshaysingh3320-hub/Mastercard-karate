package com.sendbox.runners;

import com.intuit.karate.Runner;
import com.intuit.karate.Results;
import com.sendbox.Utils.AllureUtility;
import com.sendbox.Utils.EnvConfigUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BaseRunner {

    private static final Logger logger = LogManager.getLogger(BaseRunner.class);

    /**
     * Runs Karate feature files with specified environment and tags.
     * @param featurePath Path to the feature file(s)
     * @param env Environment name (e.g., "qa", "dev")
     * @param tags Tag expression (e.g., "@smoke", "~@ignore")
     * @return Karate Results object
     */
    public Results runFeature(String featurePath, String env,String tags) {
        logger.info("Starting Karate test for environment: {}",env);
        logger.info("Feature path: {}", featurePath);
        logger.info("Tags: {}", tags);

        // Load environment-specific properties
        //EnvConfigUtil.loadConfig(env);

        // Inject properties into system for Karate to access
        EnvConfigUtil.getAllProperties().forEach((key, value) -> {
            System.setProperty(key.toString(), value.toString());
        });

        Results results = Runner.path(featurePath)
                //.karateEnv(env)
                .tags(tags)
                .outputCucumberJson(true)
                .reportDir("target/karate-reports/" + env)
                .parallel(1);
        String reportDir = results.getReportDir();
        System.setProperty("karate.report.dir." + env, reportDir);
        System.setProperty("karate.report.dir", reportDir);

        logger.info("Karate test execution completed.");
        logger.info("Total Scenarios run: {}", results.getScenariosTotal());
        logger.info("Scenarios Passed: {}", results.getScenariosPassed());
        logger.info("Error Messages: {}", results.getErrorMessages());
        logger.info("Features Failed: {}", results.getFeaturesFailed());
        logger.info("Failures: {}", results.getFailCount());

        AllureUtility.attachJson("Failure Trace",reportDir);
        AllureUtility.attachText("runner-summary-" + env + ".txt", "ReportDir=" + reportDir);



        if (results.getFailCount() > 0) {
            logger.error("Test failures: {}", results.getErrorMessages());
        }

        return results;
    }
}