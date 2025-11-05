package com.biworldwide.nopcommerce.runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features", // path to your feature files
        glue = {"com/biworldwide/nopcommerce/stepDefinitions"},         // package containing step definitions
        plugin = {
                "pretty",                          // readable console output
                "html:target/cucumber-reports.html", // HTML report
                "json:target/cucumber-reports.json",  // JSON report
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:" // ExtentReports adapter
        },
        monochrome = true                         // clean console output
       )
public class TestRunner {
}

