package com.displaybookselves.pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Homepage {
	WebDriver driver;
	WebDriverWait wait;

	public Homepage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = "li.topnav_item.livingunit")
	private WebElement livingTab;

	@FindBy(xpath = "//a[@href='/bookshelf?src=g_topnav_living_living-storage_bookshelves']")
	private WebElement bookshelvesLink;

	@FindBy(xpath = "(//*[name()='path'][@fill-rule='evenodd'])[4]")
	private WebElement loginicon;

	@FindBy(xpath = "//html/body/div[1]/header/div[2]/div/nav/div/ul/li[4]/span")
	private WebElement Living;

	@FindBy(xpath = "//span[@class='header-icon-link user-profile-icon']//*[name()='svg']")
    WebElement profileIcon;
 
    @FindBy(xpath = "//a[@id='header-icon-login']")
    WebElement loginButton;
    
	public void hoverOverProfileIcon() {
        new Actions(driver).moveToElement(profileIcon).perform();
    }
 
    public void clickLogin() {
    	JavascriptExecutor js = (JavascriptExecutor) driver;
    	js.executeScript("arguments[0].click();", loginButton);
    }
	public void clickOnBookshelves() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Hover over Living tab
		Actions actions = new Actions(driver);
		actions.moveToElement(livingTab).perform();

		// Wait and click Bookshelves
		wait.until(ExpectedConditions.elementToBeClickable(bookshelvesLink)).click();
		System.out.println("Bookshelves clicked.");
	}

	public String titelValidation() {
		String actTitle = driver.getTitle();
		return actTitle;
	}
}
