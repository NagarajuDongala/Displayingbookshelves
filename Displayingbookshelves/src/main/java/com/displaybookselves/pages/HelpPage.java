package com.displaybookselves.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.displaybookselves.utils.ConfigReader;

public class HelpPage {

    WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "//a[@class='inherit contact-channel'][normalize-space()='Help']")
    WebElement help;

    @FindBy(id = "help-center-search-input")
    WebElement searchInput;

    @FindBy(xpath = "//div[@class='help-center-suggestion tt-selectable'][contains(text(),'What is the estimated')]")
    WebElement query;

    @FindBy(xpath = "//p[contains(text(),'To know the tentative delivery date for your city,')]")
    WebElement queryAnswer;

    public HelpPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getImplicitWait()));
        PageFactory.initElements(driver, this);
    }

    public void search() {
        wait.until(ExpectedConditions.visibilityOf(help));
        help.click();

        wait.until(ExpectedConditions.visibilityOf(searchInput));
        searchInput.sendKeys(ConfigReader.getHelpSearch());

        wait.until(ExpectedConditions.elementToBeClickable(query));
        query.click();
    }

    public boolean isDeliveryInfoDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(queryAnswer));
            return queryAnswer.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
