package com.displaybookselves.pages;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.displaybookselves.utils.ConfigReader;

public class SocialMedia {

    private WebDriver driver;
    private WebDriverWait wait;
    private String homeId;

    // 🔁 Global Locators using @FindBy

    @FindBy(xpath = "//div[@class='icofont-social-pinterest']")
    private WebElement pinterestIcon;

    @FindBy(xpath = "//div[@class='icofont-social-instagram']")
    private WebElement instagramIcon;

    public SocialMedia(WebDriver driver, WebDriverWait wait, String homeId) {
        this.driver = driver;
        this.wait = wait;
        this.homeId = homeId;
        PageFactory.initElements(driver, this);
    }

    public String goToFacebook() throws InterruptedException {
    	WebElement facebookIcon=driver.findElement(By.xpath("//div[@class='icofont-facebook']"));
        scrollToElement(facebookIcon);
        Thread.sleep(1000);
        wait.until(ExpectedConditions.visibilityOf(facebookIcon)).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(ConfigReader.getImplicitWait()));
        return switchToNewTabAndGetTitle();
    }

    public String goToPinterest() {
        scrollToElement(pinterestIcon);
        wait.until(ExpectedConditions.visibilityOf(pinterestIcon)).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(ConfigReader.getImplicitWait()));
        return switchToNewTabAndGetTitle();
    }

    public String goToInstagram() {
        scrollToElement(instagramIcon);
        wait.until(ExpectedConditions.elementToBeClickable(instagramIcon)).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(ConfigReader.getImplicitWait()));
        return switchToNewTabAndGetTitle();
    }

    private void scrollToElement(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(false);", element);
    }

    private String switchToNewTabAndGetTitle() {
        Set<String> allWindowHandles = driver.getWindowHandles();
        for (String handle : allWindowHandles) {
            if (!handle.equals(homeId)) {
                driver.switchTo().window(handle);
                wait.until(driver1 -> !driver1.getTitle().isEmpty());
                String title = driver.getTitle();
                driver.close();
                driver.switchTo().window(homeId);
                return title;
            }
        }
        return null;
    }
}
