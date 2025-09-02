package com.displaybookselves.pages;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.displaybookselves.utils.ConfigReader;
import com.displaybookselves.utils.ExcelUtil;

public class StudyChair {

	private WebDriver driver;
	private WebDriverWait wait;
	private Actions action;
	private JavascriptExecutor js;

	@FindBy(xpath = "//span[normalize-space()='Study']")
	private WebElement studyMenu;

	@FindBy(xpath = "//span[normalize-space()='Study Chairs']")
	private WebElement studyChairOption;

	public StudyChair(WebDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
		this.action = new Actions(driver);
		this.js = (JavascriptExecutor) driver;
		PageFactory.initElements(driver, this);
	}

	public void navigateToStudyChairs() throws InterruptedException {
		Thread.sleep(3000); // Let page load
		action.moveToElement(studyMenu).perform();

		wait.until(ExpectedConditions.visibilityOf(studyChairOption));
		wait.until(ExpectedConditions.elementToBeClickable(studyChairOption));

		try {
			studyChairOption.click();
		} catch (ElementNotInteractableException e) {
			js.executeScript("arguments[0].scrollIntoView(true);", studyChairOption);
			js.executeScript("arguments[0].click();", studyChairOption);
		}
	}

	public Map<String, String> getTop3StudyChairs() throws InterruptedException {
		Thread.sleep(2000); // Wait for products to load

		Map<String, String> top3Chairs = new LinkedHashMap<>();

		List<WebElement> chairNames = driver.findElements(By.xpath("//span[@class='name']"));
		List<WebElement> chairPrices = driver.findElements(By.xpath("//div[@class='price-number']/span"));

		for (int i = 0; i < 3 && i < chairNames.size() && i < chairPrices.size(); i++) {
			String name = chairNames.get(i).getText();
			String price = chairPrices.get(i).getText();
			top3Chairs.put(name, price);
		}

		return top3Chairs;
	}

	public void writeStudyChairsIntoExcel(String sheetName) throws InterruptedException {
		ExcelUtil.createSheet(sheetName);
		XSSFSheet sheet = ExcelUtil.sheet;

		Map<String, String> data = getTop3StudyChairs();

		XSSFRow headerRow = sheet.createRow(0);
		headerRow.createCell(0).setCellValue("Study Chair Name");
		headerRow.createCell(1).setCellValue("Price");

		int rowIndex = 1;
		for (Map.Entry<String, String> entry : data.entrySet()) {
			XSSFRow row = sheet.createRow(rowIndex++);
			row.createCell(0).setCellValue(entry.getKey());
			row.createCell(1).setCellValue(entry.getValue());
		}

		ExcelUtil.saveToFile(ConfigReader.getExcelWritePath());
	}
}
