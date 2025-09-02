package com.displaybookselves.hooks;

import java.io.ByteArrayInputStream;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.displaybookselves.base.BaseClass;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;

public class Hooks {

    static WebDriver driver;
    static Properties properties;

    // Runs once before all scenarios
    @BeforeAll
    public static void globalSetup() throws Exception {
        // Read browser from config.properties, not from testng.xml
        properties = BaseClass.getProperties();
        String browser = properties.getProperty("browser");

        if (browser == null || browser.isEmpty()) {
            throw new RuntimeException("Browser not specified in config.properties");
        }

        driver = BaseClass.initilizeBrowser(browser);
        System.out.println("Browser initialized: " + browser);

        String baseUrl = properties.getProperty("appURL");
        driver.get(baseUrl);
        System.out.println("Navigated to: " + baseUrl);
    }

    // Runs before each scenario
    @Before
    public void beforeScenario(Scenario scenario) {
        System.out.println("Starting scenario: " + scenario.getName());

        if (scenario.getSourceTagNames().contains("@Retry")) {
            retryScenario(() -> {
                // Any setup logic here if needed
            }, 2);
        }
    }

    // Runs after each scenario
    @After
    public void afterScenario(Scenario scenario) {
        if (scenario.isFailed()) {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            // Attach screenshot to report tool if needed
			Allure.addAttachment("Screenshot on Failure", new ByteArrayInputStream(screenshot));

            System.out.println("Screenshot captured for failed scenario: " + scenario.getName());
        }

        System.out.println("Finished scenario: " + scenario.getName());
    }

    // Runs once after all scenarios
    @AfterAll
    public static void globalTeardown() {
        if (driver != null) {
            driver.quit();
            System.out.println("🛑 Browser closed after all scenarios.");
        }
    }

    // Retry logic for flaky setup
    public static void retryScenario(Runnable runnable, int maxRetries) {
        int attempt = 0;
        while (attempt <= maxRetries) {
            try {
                runnable.run();
                return;
            } catch (Exception e) {
                attempt++;
                System.out.println("Scenario retry " + attempt + ": " + e.getMessage());
                if (attempt > maxRetries) {
                    throw new RuntimeException("Scenario setup failed after " + maxRetries + " retries", e);
                }
            }
        }
    }
}
