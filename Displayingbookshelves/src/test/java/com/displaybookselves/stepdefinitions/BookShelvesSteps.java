package com.displaybookselves.stepdefinitions;

import java.util.Map;

import java.util.concurrent.TimeoutException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.displaybookselves.base.BaseClass;
import com.displaybookselves.pages.BookShelvesPage;
import com.displaybookselves.pages.FindStore;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BookShelvesSteps {

    private static final Logger logger = LogManager.getLogger(BookShelvesSteps.class);

    FindStore findstore;
    BookShelvesPage bookShelvesPage;
    Map<String, String> topShelves;

    @When("I am on the BookShelves page")
    public void i_click_on_bookshelves_section() {
    	findstore = new FindStore(BaseClass.driver);
        logger.info("Clicking on Bookshelves section...");
        findstore.clickOnBookshelves();
        logger.info("Clicked on Bookshelves section.");
    }

    @When("I set the price filter")
    public void i_set_the_price_filter() throws TimeoutException {
        bookShelvesPage = new BookShelvesPage(BaseClass.driver, BaseClass.wait);
        bookShelvesPage.setPriceFilter();
        logger.info("Price filter applied.");
    }

    @When("I select the {string} storage type")
    public void i_select_the_storage_type(String type) {
        logger.info("Selecting storage type: {}", type);
        if (type.equalsIgnoreCase("Open")) {
            bookShelvesPage.selectOpenStorageType();
            logger.info("Open storage type selected.");
        } else {
            logger.error("Unsupported storage type: {}", type);
            throw new IllegalArgumentException("Unsupported storage type: " + type);
        }
    }

    @When("I apply the {string} filter")
    public void i_apply_the_filter(String filter) throws TimeoutException {
        logger.info("Applying filter: {}", filter);
        if (filter.equalsIgnoreCase("In Stock Only")) {
            bookShelvesPage.filterInStock();
            logger.info("In Stock Only filter applied.");
        } else {
            logger.error("Unsupported filter: {}", filter);
            throw new IllegalArgumentException("Unsupported filter: " + filter);
        }
    }

    @When("I extract the top 3 bookshelves")
    public void i_extract_the_top_3_bookshelves() throws InterruptedException {
        topShelves = bookShelvesPage.getTop3BookShelves();
        logger.info("Top 3 bookshelves extracted.");
    }

    @Then("I save the top 3 bookshelves into an Excel sheet named {string}")
    public void i_save_the_top_3_bookshelves_into_an_excel_sheet_named(String sheetName) throws InterruptedException {
        bookShelvesPage.writeBookShelvesIntoExcel(sheetName);
        logger.info("Saved top 3 bookshelves to Excel sheet: {}", sheetName);

        topShelves.forEach((name, price) -> logger.info("{} - {}", name, price));
    }
}
