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

import com.displaybookselves.base.BaseClass;
import com.displaybookselves.utils.ConfigReader;
import com.displaybookselves.utils.ExcelUtil;

public class FindStore {

	// TODO Auto-generated method stub
	public WebDriver driver;
	public WebDriverWait wait;

	public FindStore(WebDriver driver) {
		this.driver = driver;
		this.wait = BaseClass.wait;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[normalize-space()='Find a Store']")
	private WebElement findStoreLink;
	
	@FindBy(tagName = "center")
	private List<WebElement> centerElements;
	
	@FindBy(css = "li.topnav_item.livingunit")
	private WebElement livingTab;

	@FindBy(xpath = "//a[@href='/bookshelf?src=g_topnav_living_living-storage_bookshelves']")
	private WebElement bookshelvesLink;

	@FindBy(xpath = "(//*[name()='path'][@fill-rule='evenodd'])[4]")
	private WebElement loginicon;

	@FindBy(xpath = "//html/body/div[1]/header/div[2]/div/nav/div/ul/li[4]/span")
	private WebElement Living;


	public List<String> cityLocation() {
		// Scroll into view and wait until clickable
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", findStoreLink);
		new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.elementToBeClickable(findStoreLink));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", findStoreLink);

		List<String> cityNames = new ArrayList<>();
		for (WebElement center : centerElements) {
			List<WebElement> images = center.findElements(By.tagName("img"));
			for (WebElement img : images) {
				String alt = img.getAttribute("alt");
				String city;
				if (alt != null && alt.startsWith("http")) {
					String[] parts = alt.split("/");
					String filename = parts[parts.length - 1];
					city = filename.split("-City-store-")[1].split("\\.")[0];
				} else {
					city = alt;
				}

				if (city != null && city.toLowerCase().endsWith("-store")) {
					city = city.substring(0, city.length() - 6);
				}

				cityNames.add(city);
			}
		}
		return cityNames;
	}
	public void clickOnBookshelves() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Hover over Living tab
		Actions actions = new Actions(driver);
		actions.moveToElement(livingTab).perform();

		// Wait and click Bookshelves
		wait.until(ExpectedConditions.elementToBeClickable(bookshelvesLink)).click();
	}

	public void writeStoreLocationsToExcel(String sheetName) {
		ExcelUtil.createSheet(sheetName);
		XSSFSheet sheet = ExcelUtil.sheet;

		List<String> data = cityLocation();

		// Create header row
		XSSFRow headerRow = sheet.createRow(0);
		headerRow.createCell(0).setCellValue("StoreLocation");
		// Write data rows
		int rowIndex = 1;
		for (String city : data) {
			XSSFRow row = sheet.createRow(rowIndex++);
			row.createCell(0).setCellValue(city);

		}
		// Save to file
		ExcelUtil.saveToFile(ConfigReader.getExcelWritePath());
	}

}
