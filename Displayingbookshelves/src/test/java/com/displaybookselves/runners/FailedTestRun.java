package com.displaybookselves.runners;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

import org.testng.SkipException;
import org.testng.annotations.BeforeClass;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "@target/failed_scenarios.txt",
    glue = {
        "com.displaybookselves.stepdefinitions",
        "com.displaybookselves.hooks"
    },
    plugin = {
        "pretty",
        "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
        "html:target/rerun-cucumber-reports.html",
        "json:target/rerun-cucumber.json"
    },
    dryRun = false,
    monochrome = true
)
public class FailedTestRun extends AbstractTestNGCucumberTests {

	@BeforeClass
	public void checkFailedScenariosFile() {
		try {
			File rerunFile = new File("target/failed_scenarios.txt");
			if (!rerunFile.exists()) {
				System.out.println("failed_scenarios.txt does not exist.");
				throw new SkipException("No failed scenarios to rerun. Skipping FailedTestRun.");
			}

			List<String> lines = Files.readAllLines(Paths.get("target/failed_scenarios.txt"));
			if (lines.isEmpty()) {
				System.out.println("failed_scenarios.txt is empty.");
				throw new SkipException("No failed scenarios to rerun. Skipping FailedTestRun.");
			}

			System.out.println("FailedTestRun will execute the following failed scenarios:");
			lines.forEach(System.out::println);

		} catch (Exception e) {
			System.out.println("Error reading failed_scenarios.txt: " + e.getMessage());
			throw new SkipException("Error checking failed_scenarios.txt: " + e.getMessage());
		}
	}
}
