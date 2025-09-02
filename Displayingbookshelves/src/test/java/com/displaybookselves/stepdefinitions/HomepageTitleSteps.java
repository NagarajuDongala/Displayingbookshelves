package com.displaybookselves.stepdefinitions;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

import com.displaybookselves.base.BaseClass;
import com.displaybookselves.pages.Homepage;
import com.displaybookselves.utils.ScreenshotUtil;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class HomepageTitleSteps {

    private static final Logger logger = LogManager.getLogger(HomepageTitleSteps.class);
    Homepage homepage;

    @Given("I am on the Urban Ladder home page for title validation")
    public void i_am_on_the_homepage() {
        homepage = new Homepage(BaseClass.driver);
        logger.info("Initialized Homepage object for title validation.");
    }

    @Then("the page title should contain {string}")
    public void the_page_title_should_contain(String expectedTitleFragment) {
        String actualTitle = homepage.titelValidation();
        logger.info("Actual page title: {}", actualTitle);
        Assert.assertTrue(actualTitle.contains(expectedTitleFragment), "Title does not contain expected text.");
    }

    @Then("I capture a screenshot named {string}")
    public void i_capture_a_screenshot_named(String screenshotName) {
        String path = ScreenshotUtil.captureScreenshot(BaseClass.driver, screenshotName);
        Assert.assertNotNull(path, "Screenshot capture failed.");
        logger.info("Screenshot saved at: {}", path);
    }

}
