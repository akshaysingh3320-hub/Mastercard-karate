package com.sendbox.runners;

import com.intuit.karate.Results;
import org.testng.annotations.Test;

public class DevEnvRunner extends BaseRunner {

    @Test
    public void runTaggedDevFeatures() {
        String featurePath = "classpath:features";
        String environment = "dev";
        String tags = "@public"; // Change this to any tag expression you need

        Results results = runFeature(featurePath,environment,tags);

        if (results.getFailCount() > 0) {
            throw new RuntimeException("Karate tests failed for tag: " + tags);
        }
    }
}