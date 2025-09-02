package com.displaybookselves.stepdefinitions;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.displaybookselves.base.BaseClass;
import com.displaybookselves.pages.SocialMedia;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SocialMediaSteps {

    private static final Logger logger = LogManager.getLogger(SocialMediaSteps.class);

    WebDriver driver;
    WebDriverWait wait;
    SocialMedia socialMedia;
    String homeId;

    String facebookTitle;
    String pinterestTitle;
    String instagramTitle;

    @Given("I am on the Urban Ladder homepage for social media validation")
    public void i_am_on_homepage() {
        driver = BaseClass.driver;
        homeId = driver.getWindowHandle();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        socialMedia = new SocialMedia(driver, wait, homeId);
        logger.info("Initialized SocialMedia page object.");
    }

    @When("I click on the Facebook icon")
    public void i_click_facebook_icon() throws InterruptedException {
        facebookTitle = socialMedia.goToFacebook();
        logger.info("Clicked Facebook icon. Page title: {}", facebookTitle);
        Assert.assertNotNull(facebookTitle, "Facebook page title should not be null.");
    }

    @When("I click on the Pinterest icon")
    public void i_click_pinterest_icon() {
        pinterestTitle = socialMedia.goToPinterest();
        logger.info("Clicked Pinterest icon. Page title: {}", pinterestTitle);
        Assert.assertNotNull(pinterestTitle, "Pinterest page title should not be null.");
    }

    @When("I click on the Instagram icon")
    public void i_click_instagram_icon() {
        instagramTitle = socialMedia.goToInstagram();
        logger.info("Clicked Instagram icon. Page title: {}", instagramTitle);
        Assert.assertNotNull(instagramTitle, "Instagram page title should not be null.");
    }

    @Then("the Facebook page title should contain {string}")
    public void the_facebook_page_title_should_contain(String expectedTitle) {
        logger.info("Validating Facebook title...");
        Assert.assertTrue(facebookTitle.contains(expectedTitle), "Facebook title mismatch.");
        logger.info("Facebook title validation passed.");
    }

    @Then("the Pinterest page title should contain {string}")
    public void the_pinterest_page_title_should_contain(String expectedTitle) {
        logger.info("Validating Pinterest title...");
        Assert.assertTrue(pinterestTitle.contains(expectedTitle), "Pinterest title mismatch.");
        logger.info("Pinterest title validation passed.");
    }

    @Then("the Instagram page title should contain {string}")
    public void the_instagram_page_title_should_contain(String expectedTitle) {
        logger.info("Validating Instagram title...");
        Assert.assertTrue(instagramTitle.contains(expectedTitle), "Instagram title mismatch.");
        logger.info("Instagram title validation passed.");
    }
}
