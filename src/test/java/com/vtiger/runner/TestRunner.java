package com.vtiger.runner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(


        features="src/test/resources/Features/"
        ,glue="com.vtiger.stepsdefinitions"
        ,dryRun = true
        ,plugin = {"pretty", "html:target/cucumber-reports"}

)
public class TestRunner extends AbstractTestNGCucumberTests {
}
