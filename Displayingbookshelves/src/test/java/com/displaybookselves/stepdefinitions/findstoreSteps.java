package com.displaybookselves.stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.displaybookselves.base.BaseClass;
import com.displaybookselves.pages.FindStore;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class findstoreSteps {

    WebDriver driver;
    WebDriverWait wait;
    FindStore findStore;

    @Given("I am on the Urban Ladder homepage for store location")
    public void i_am_on_the_homepage() {
//        driver = new ChromeDriver();
//        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        driver.manage().window().maximize();
//        driver.get("https://www.urbanladder.com/");
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    		driver=BaseClass.driver;
        findStore = new FindStore(driver);
    }

    @When("I navigate to the Find a Store section")
    public void i_navigate_to_find_store_section() {
        // This method triggers the click and data extraction
        findStore.cityLocation();
    }

    @Then("I should extract all store locations and save them to Excel sheet named {string}")
    public void i_should_extract_and_save_store_locations(String sheetName) {
        findStore.writeStoreLocationsToExcel(sheetName);
        System.out.println("Store locations saved to Excel sheet: " + sheetName);
        //driver.quit();
    }
}
