package com.displaybookselves.stepdefinitions;

import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.displaybookselves.base.BaseClass;
import com.displaybookselves.pages.StudyChair;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.testng.Assert;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class StudyChairSteps {

    private static final Logger logger = LogManager.getLogger(StudyChairSteps.class);

    WebDriver driver;
    WebDriverWait wait;
    StudyChair studyChair = new StudyChair(BaseClass.driver, BaseClass.wait);
    Map<String, String> chairsData;

    @When("I navigate to the Study Chairs section")
    public void i_navigate_to_study_chairs_section() throws InterruptedException {
        logger.info("Navigating to Study Chairs section...");
        studyChair.navigateToStudyChairs();
        chairsData = studyChair.getTop3StudyChairs();

        logger.info("Validating extracted study chairs...");
        Assert.assertEquals(chairsData.size(), 3, "Expected 3 study chairs");

        for (Map.Entry<String, String> entry : chairsData.entrySet()) {
            Assert.assertTrue(!entry.getKey().trim().isEmpty(), "Chair name should not be empty");
            Assert.assertTrue(!entry.getValue().trim().isEmpty(), "Chair price should not be empty");
            logger.info("Chair: {} - Price: {}", entry.getKey(), entry.getValue());
        }
    }

    @Then("I should extract the top 3 study chairs and save them to Excel sheet named {string}")
    public void i_should_extract_and_save_study_chairs(String sheetName) throws InterruptedException {
        logger.info("Saving study chairs to Excel sheet: {}", sheetName);
        studyChair.writeStudyChairsIntoExcel(sheetName);
        logger.info("Top 3 study chairs successfully saved to Excel sheet: {}", sheetName);

        // Optional: Add assertion to verify Excel file creation if utility supports it
        // Assert.assertTrue(ExcelUtil.isFileCreated(ConfigReader.getExcelWritePath()), "Excel file should exist");
    }
}
