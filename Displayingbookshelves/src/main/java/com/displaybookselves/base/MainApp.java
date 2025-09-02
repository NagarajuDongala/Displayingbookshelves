package com.displaybookselves.base;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.displaybookselves.pages.BeingAtHome;
import com.displaybookselves.pages.BookShelvesPage;
import com.displaybookselves.pages.FindStore;
import com.displaybookselves.pages.HelpPage;
import com.displaybookselves.pages.Homepage;
import com.displaybookselves.pages.Login;
import com.displaybookselves.pages.ShippingAddress;
import com.displaybookselves.pages.SocialMedia;
import com.displaybookselves.pages.StudyChair;
import com.displaybookselves.pages.WishList;
import com.displaybookselves.utils.ConfigReader;
import com.displaybookselves.utils.ScreenshotUtil;

public class MainApp {

	// Declare WebDriver and WebDriverWait
	static WebDriver driver;
	static WebDriverWait wait;

	// Declare all page objects
	static Login login;
	static SocialMedia socialMedia;
	static FindStore findStore;
	static Homepage homepage;
	static BookShelvesPage bookShelvesPage;
	static StudyChair studyChairPage;
	static BeingAtHome beingAtHomePage;
	static WishList wishListPage;
	static ShippingAddress shippingAddress;
	static HelpPage helpPage;

	public static void main(String[] args) throws InterruptedException, TimeoutException {

		// Initialize WebDriver and WebDriverWait
		driver = DriverSetup.initializeDriver(ConfigReader.getBrowser());
		driver.manage().window().maximize();
		driver.get(ConfigReader.getAppUrl());
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Initialize all page objects
		login = new Login(driver);
		homepage = new Homepage(driver);
		bookShelvesPage = new BookShelvesPage(driver, wait);
		studyChairPage = new StudyChair(driver, wait);
		findStore = new FindStore(driver);
		beingAtHomePage = new BeingAtHome(driver);
		wishListPage = new WishList(driver);
		shippingAddress = new ShippingAddress(driver);
		helpPage = new HelpPage(driver);

		// 1. Login
		
        homepage.hoverOverProfileIcon();
        homepage.clickLogin();
		
		// 2. Title Validation
		homepage.titelValidation();
		ScreenshotUtil.captureScreenshot(driver, "HomePage");

		// 3. Social Media
		String homeWindow = driver.getWindowHandle();
		socialMedia = new SocialMedia(driver, wait, homeWindow);

		String facebookUrl = socialMedia.goToFacebook();
		String instagramUrl = socialMedia.goToInstagram();
		String pinterestUrl = socialMedia.goToPinterest();

		Assert.assertTrue(facebookUrl.toLowerCase().contains("facebook"), "Failed to navigate into Facebook");
		System.out.println("Successfully navigated into Facebook");

		Assert.assertTrue(instagramUrl.toLowerCase().contains("instagram"), "Failed to navigate into Instagram");
		System.out.println("Successfully navigated into Instagram");

		Assert.assertTrue(pinterestUrl.toLowerCase().contains("pinterest"), "Failed to navigate into Pinterest");
		System.out.println("Successfully navigated into Pinterest");

		System.out.println("All the Social Media icons are successfully validated");

		// 4. Find Store
		List<String> storeCities = findStore.cityLocation();
		findStore.writeStoreLocationsToExcel("Stores");

		System.out.println("------Cities where stores are present------");
		for (String city : storeCities) {
			System.out.println(city);
		}

		// 5. Book Shelves
		homepage.clickOnBookshelves();

		bookShelvesPage.setPriceFilter();
		bookShelvesPage.selectOpenStorageType();
		bookShelvesPage.filterInStock();
		Map<String, String> top3BookShelves = bookShelvesPage.getTop3BookShelves();
		bookShelvesPage.writeBookShelvesIntoExcel("Books");

		System.out.println("----------Top 3 BookShelves----------");
		for (Map.Entry<String, String> entry : top3BookShelves.entrySet()) {
			System.out.println(entry.getKey() + " - " + entry.getValue());
		}

		// 6. Study Chairs
		studyChairPage.navigateToStudyChairs();
		Map<String, String> top3StudyChairs = studyChairPage.getTop3StudyChairs();
		studyChairPage.writeStudyChairsIntoExcel("Study Chairs");

		System.out.println("--------Top 3 Study Chairs--------");
		for (Map.Entry<String, String> entry : top3StudyChairs.entrySet()) {
			System.out.println(entry.getKey() + " - " + entry.getValue());
		}

		// 7. Being At Home Categories
		beingAtHomePage.searchAndOpenCategoryFilter();
		List<String> categoryList = beingAtHomePage.getCategoryList();
		beingAtHomePage.writeCategoryToExcel("Categories", categoryList);

		// 8. Wishlist
		wishListPage.wishList();

		// 9. Shipping Address
		shippingAddress.fillShippingAddressFromExcelInvalid();
		shippingAddress.fillShippingAddressFromExcel();

		// 10. FAQ Page
		helpPage.search();
		ScreenshotUtil.captureScreenshot(driver, "Help");
		// Close browser
		DriverSetup.quitDriver();
	}
}
