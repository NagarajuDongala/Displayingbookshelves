package com.displaybookselves.stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.displaybookselves.base.BaseClass;
import com.displaybookselves.pages.WishList;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class WishListSteps {

    WebDriver driver;
    WebDriverWait wait;
    WishList wishList;

    @Given("I am on the Urban Ladder homepage for wishlist")
    public void i_am_on_the_homepage() {
//        driver = new ChromeDriver();
//        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        driver.manage().window().maximize();
//        driver.get("https://www.urbanladder.com/");
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	wishList = new WishList(BaseClass.driver);
        
    }

    @When("I search for a product and add it to the wishlist")
    public void i_search_and_add_to_wishlist() {
        wishList.wishList();
    }

    @Then("I should validate the wishlist and proceed to checkout")
    public void i_validate_wishlist_and_checkout() {
        System.out.println("Wishlist flow completed. Checkout initiated.");
        //driver.quit();
    }
}
