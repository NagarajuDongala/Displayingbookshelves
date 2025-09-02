package com.displaybookselves.runners;

import org.testng.annotations.AfterSuite;

import com.displaybookselves.utils.AllureReportOpener;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


// Optional: import your own report opener utility if needed
// import com.displaybookselves.utils.AllureReportOpener;

@CucumberOptions(
    features = {
        "src/test/resources/features",
    },
    glue = { "com.displaybookselves.stepdefinitions", "com.displaybookselves.hooks" },
    		plugin = {
    		        "pretty",
    		        "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
    		        "html:target/cucumber-reports.html",
    		        "json:target/cucumber.json",
    		        // Uncomment the following line to enable Extent Reports
//    						"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
    		        "rerun:target/failed_scenarios.txt"
    		    },
    		 
    dryRun = false,
    monochrome=false,
    publish=false
)
public class TestRun extends AbstractTestNGCucumberTests {
	@AfterSuite
	public void afterSuite()
	{
		AllureReportOpener.openAllureReport();
	}

}
