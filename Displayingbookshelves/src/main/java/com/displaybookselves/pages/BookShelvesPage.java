package com.displaybookselves.pages;

import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeoutException;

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

public class BookShelvesPage {

    public WebDriver driver;
    public WebDriverWait wait;
    public Actions action;
    public JavascriptExecutor js;

    public BookShelvesPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        this.action = new Actions(driver);
        this.js = (JavascriptExecutor) driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//li[@data-group='price']")
    WebElement price;

    @FindBy(xpath = "//div[@class='noUi-handle noUi-handle-upper']")
    WebElement priceSlider;

    @FindBy(xpath = "//ul[@class='grouplist clearfix']/li[2]")
    WebElement openStorageHover;

    @FindBy(id = "filters_storage_type_Open")
    WebElement openStorageCheckbox;

    @FindBy(id = "filters_availability_In_Stock_Only")
    WebElement inStockCheckbox;

    @FindBy(xpath = "//span[normalize-space()='Furniture Home']")
	WebElement homeBtn;

    // Adjusts the price slider to filter products by price less than 15000
    public void setPriceFilter() throws TimeoutException {
        action.moveToElement(price).perform();
        waitForVisibility(driver, priceSlider, 10);
        action.dragAndDropBy(priceSlider, -232, 0).build().perform();
    }

    // Selects the "Open" storage type filter
    public void selectOpenStorageType() {
        action.moveToElement(openStorageHover).build().perform();
        js.executeScript("arguments[0].click()", openStorageCheckbox);
    }

    // Applies the "In Stock Only" filter
    public void filterInStock() throws TimeoutException {
        waitForClickability(driver, inStockCheckbox, 10);
        js.executeScript("arguments[0].click()", inStockCheckbox);
    }

    // Extracts the top 3 visible bookshelves and their prices
    public Map<String, String> getTop3BookShelves() throws InterruptedException {
    	Thread.sleep(5000);
        Map<String, String> top3BookShelves = new LinkedHashMap<>();

        List<WebElement> updatedNames = driver.findElements(By.xpath("//span[@class='name']"));
        List<WebElement> updatedPrices = driver.findElements(By.xpath("//div[@class='price-number']/span"));

        for (int i = 0; i < 3 && i < updatedNames.size() && i < updatedPrices.size(); i++) {
            String name = updatedNames.get(i).getText();
            String price = updatedPrices.get(i).getText();
            top3BookShelves.put(name, price);
        }

        return top3BookShelves;
    }

    public void writeBookShelvesIntoExcel(String sheetName) throws InterruptedException {
        ExcelUtil.createSheet(sheetName);
        XSSFSheet sheet = ExcelUtil.sheet;

        Map<String, String> data = getTop3BookShelves();

        XSSFRow headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("BookShelf Name");
        headerRow.createCell(1).setCellValue("Price");

        int rowIndex = 1;
        for (Map.Entry<String, String> entry : data.entrySet()) {
            XSSFRow row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(entry.getKey());
            row.createCell(1).setCellValue(entry.getValue());
        }

        ExcelUtil.saveToFile(ConfigReader.getExcelWritePath());
    	wait.until(ExpectedConditions.elementToBeClickable(homeBtn)).click();

    }

    public static void waitForVisibility(WebDriver driver, WebElement element, int seconds) throws TimeoutException {
        new WebDriverWait(driver, Duration.ofSeconds(seconds))
		    .until(ExpectedConditions.visibilityOf(element));
    }

    public static void waitForClickability(WebDriver driver, WebElement element, int seconds) throws TimeoutException {
        new WebDriverWait(driver, Duration.ofSeconds(seconds))
		    .until(ExpectedConditions.elementToBeClickable(element));
    }
}