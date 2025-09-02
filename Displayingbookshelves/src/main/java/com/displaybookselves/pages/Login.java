package com.displaybookselves.pages;

import java.util.concurrent.TimeoutException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Login {
	
    private WebDriver driver;
    WebDriverWait wait;
    
    public Login(WebDriver driver) {
    	this.driver = driver;
    	PageFactory.initElements(driver, this);
    }
    
    @FindBy(xpath = "//div[@id='password-credentials']//input[@id='spree_user_email']")
    WebElement emailField;
 
    @FindBy(xpath = "//div[@class='password-wrap']//input[@id='spree_user_password']")
    WebElement passwordField;
 
    @FindBy(xpath = "//*[@id=\"ul_site_login\"]")
    WebElement loginBtn;
    
    @FindBy(xpath = "//div[contains(text(),'The email or password you entered is incorrect. Pl')]")
    WebElement errorMessage;
    
    @FindBy(xpath = "//label[normalize-space()='This field is required.']")
    WebElement passwordError;
    
    @FindBy(xpath = "//label[@for='spree_user_email']")
    WebElement emailError;
 
 
    public void enterEmail(String email) throws TimeoutException {
        BookShelvesPage.waitForClickability(driver, emailField, 10);
        emailField.sendKeys(email);
    }
 
    public void enterPassword(String password) throws TimeoutException {
    	BookShelvesPage.waitForClickability(driver, passwordField, 10);
        passwordField.sendKeys(password);
    }
 
    public void submitLogin() throws TimeoutException {
    	BookShelvesPage.waitForClickability(driver, loginBtn, 10);
        loginBtn.click();
    }
    
    public String getErrorMessage() {
        return errorMessage.getText();
    }
    
    public String getPasswordErrorMessage() throws TimeoutException {
    	BookShelvesPage.waitForVisibility(driver, passwordError, 10);
    	return passwordError.getText();
    }
    
    public String getEmailErrorMessage() throws TimeoutException {
    	BookShelvesPage.waitForVisibility(driver, emailError, 10);
    	return emailError.getText();
    }
    
    public void clearEmailField() throws TimeoutException {
    	BookShelvesPage.waitForClickability(driver, emailField, 10);
        emailField.clear();
    }
 
    public void clearPasswordField() throws TimeoutException {
    	BookShelvesPage.waitForClickability(driver, passwordField, 10);
        passwordField.clear();
    }
}
