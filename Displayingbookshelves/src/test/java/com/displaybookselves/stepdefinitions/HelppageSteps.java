package com.displaybookselves.stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.displaybookselves.base.BaseClass;
import com.displaybookselves.pages.HelpPage;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HelppageSteps {

    private static final Logger logger = LogManager.getLogger(HelppageSteps.class);

    WebDriver driver = BaseClass.driver;
    HelpPage helpPage;

    @When("I navigate to the Help section and search for delivery estimate")
    public void i_navigate_to_help_and_search() {
        logger.info("Navigating to Help section and searching for delivery estimate...");
        helpPage = new HelpPage(driver);
        helpPage.search();
        logger.info("Search executed on Help page.");
    }

    @Then("I should see the expected delivery information")
    public void i_should_see_expected_delivery_info() {
        logger.info("Validating presence of delivery estimate information...");
        boolean isDeliveryInfoVisible = helpPage.isDeliveryInfoDisplayed();
        Assert.assertTrue(isDeliveryInfoVisible, "Expected delivery information should be visible.");
        logger.info("Delivery estimate information is displayed correctly.");
    }
}
