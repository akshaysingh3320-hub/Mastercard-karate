package com.sendbox.runners;


import com.intuit.karate.KarateOptions;
import com.intuit.karate.Main;
import com.intuit.karate.Results;
import com.intuit.karate.Runner;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

/**
 * Runner for executing Karate tests in the QA environment.
 */
public class QaEnvRunner extends BaseRunner {


    @Test
    public void runTaggedQaFeatures() {
        String featurePath = "classpath:features";
        String environment = "QA";
        String tags = "@public"; // Change this to any tag expression you need

        Results results = runFeature(featurePath,environment,tags);

        if (results.getFailCount() > 0) {
            throw new RuntimeException("Karate tests failed for tag: " + tags);
        }
    }
}
