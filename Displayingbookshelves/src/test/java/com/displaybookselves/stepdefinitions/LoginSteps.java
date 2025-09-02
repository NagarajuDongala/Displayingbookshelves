package com.displaybookselves.stepdefinitions;

import java.util.List;

import java.util.Map;
import java.util.concurrent.TimeoutException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.displaybookselves.base.BaseClass;
import com.displaybookselves.pages.Homepage;
import com.displaybookselves.pages.Login;
import com.displaybookselves.utils.ScreenshotUtil;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class LoginSteps {

    public static WebDriver driver;
    public static WebDriverWait wait;
    private static final Logger logger = LogManager.getLogger(LoginSteps.class);
    
    Homepage home;
    Login login;
 
    @Given("User loads login data")
    public void user_loads_login_data_from_excel() {
        logger.info("Navigating to login screen.");
        home = new Homepage(BaseClass.getDriver());
        home.hoverOverProfileIcon();
        home.clickLogin();
        logger.info("Login screen loaded successfully.");
    }
 
    @When("User logs in with the following credentials:")
    public void user_logs_in_with_credentials(DataTable dataTable) throws TimeoutException {
        login = new Login(BaseClass.getDriver());
        List<Map<String, String>> loginData = dataTable.asMaps(String.class, String.class);
 
        for (Map<String, String> row : loginData) {
            String email = row.get("email");
            String password = row.get("password");
            String scenario = row.get("scenario").trim().toLowerCase();
 
            logger.info("Running login test for" + " - Scenario: " + scenario);
 
            login.clearEmailField();
            login.clearPasswordField();
 
            String resultMessage = "";
 
            try {
                switch (scenario) {
                    case "missing_email":
                        login.enterPassword(password);
                        break;
                    case "missing_password":
                        login.enterEmail(email);
                        break;
                    default:
                        login.enterEmail(email);
                        login.enterPassword(password);
                        break;
                }
 
                login.submitLogin();
 
                switch (scenario) {
                    case "missing_email":
                        resultMessage = login.getEmailErrorMessage();
                        break;
                    case "missing_password":
                        resultMessage = login.getPasswordErrorMessage();
                        break;
                    case "invalid_login":
                        resultMessage = login.getErrorMessage();
                        break;
                    case "valid_login":
                        try {
                            String msg = login.getErrorMessage();
                            resultMessage = "Unexpected Error: " + msg;
                        } catch (Exception e) {
                            resultMessage = "Login Passed";
                            ScreenshotUtil.captureScreenshot(BaseClass.driver, "Login");
                        }
                        break;
                }
 
 
            } catch (Exception e) {
                resultMessage = "Exception: " + e.getMessage();
                logger.error("Exception during login scenario execution: ", e);
            }
            logger.info("Login result for Scenario :" + resultMessage);

        }
    }
}
