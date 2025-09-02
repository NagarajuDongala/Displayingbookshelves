package com.displaybookselves.stepdefinitions;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.displaybookselves.base.BaseClass;
import com.displaybookselves.pages.BeingAtHome;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BeingAtHomeSteps {

    private static final Logger logger = LogManager.getLogger(BeingAtHomeSteps.class);

    WebDriver driver;
    WebDriverWait wait;
    BeingAtHome beingAtHome = new BeingAtHome(BaseClass.driver);
    List<String> categories;

    @When("I search for products and open the category filter")
    public void i_search_and_open_category_filter() {
        logger.info("Searching for products and opening category filter...");
        beingAtHome.searchAndOpenCategoryFilter();
        categories = beingAtHome.getCategoryList();
        Assert.assertNotNull(categories, "Category list should not be null.");
        Assert.assertFalse(categories.isEmpty(), "Category list should not be empty.");
        logger.info("Retrieved categories:");
        for (String category : categories) {
            logger.info(" - {}", category);
        }
    }

    @Then("I should extract all available categories and save them to Excel sheet named {string}")
    public void i_should_extract_and_save_categories(String sheetName) {
        logger.info("Extracting categories to save in Excel sheet: {}", sheetName);
        Assert.assertNotNull(categories, "Category list should not be null.");
        Assert.assertFalse(categories.isEmpty(), "Category list should not be empty.");
        beingAtHome.writeCategoryToExcel(sheetName, categories);
        logger.info("Categories successfully saved to Excel sheet: {}", sheetName);
    }
}
