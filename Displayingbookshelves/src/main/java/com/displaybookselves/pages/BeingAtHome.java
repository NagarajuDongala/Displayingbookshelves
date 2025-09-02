package com.displaybookselves.pages;

import java.time.Duration;

import java.util.ArrayList;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.openqa.selenium.By;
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

public class BeingAtHome {

	WebDriver driver;
	WebDriverWait wait;

	public BeingAtHome(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "search")
	WebElement search;

	@FindBy(id = "search_button")
	WebElement searchBtn;

	@FindBy(css = "li[data-group='category']")
	WebElement catBtn;

	@FindBy(css = "ul.clearfix.options[data-filter-name='primary_category'] li.option")
	List<WebElement> categoryOptions;

	@FindBy(css = "section.header__topBar_sectionLeft a[href='/']")
	WebElement homeBtn;

	// Step 1: Perform search and open category filter
	public void searchAndOpenCategoryFilter() {
		search.sendKeys(ConfigReader.getSeachWord());
		wait.until(ExpectedConditions.elementToBeClickable(searchBtn));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", searchBtn);

		wait.until(ExpectedConditions.visibilityOf(catBtn));
		new Actions(driver).moveToElement(catBtn).perform();

		wait.until(ExpectedConditions
				.presenceOfElementLocated(By.cssSelector("ul.clearfix.options[data-filter-name='primary_category']")));
	}

	// Step 2: Extract category list
	public List<String> getCategoryList() {
		List<WebElement> categories = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
				By.cssSelector("ul.clearfix.options[data-filter-name='primary_category'] li.option")));

		List<String> categoryList = new ArrayList<>();
		System.out.println("Available Categories:");
		for (WebElement category : categories) {
			String categoryName = category.getAttribute("data-option-name");
			categoryList.add(categoryName);
		}

		wait.until(ExpectedConditions.elementToBeClickable(homeBtn)).click();
		return categoryList;
	}

	// Step 3: Write to Excel
	public void writeCategoryToExcel(String sheetName, List<String> categories) {
		ExcelUtil.createSheet(sheetName);
		XSSFSheet sheet = ExcelUtil.sheet;

		XSSFRow headerRow = sheet.createRow(0);
		headerRow.createCell(0).setCellValue("Category List");

		int rowIndex = 1;
		for (String category : categories) {
			XSSFRow row = sheet.createRow(rowIndex++);
			row.createCell(0).setCellValue(category);
		}

		ExcelUtil.saveToFile(ConfigReader.getExcelWritePath());
	}
}
