package com.saucedemoautomation.Pages;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import junit.framework.Assert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DemoSauce {
	WebDriver driver;

	public DemoSauce(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}



	/**
	 * Reusable method for Thread.sleep()
	 * @param timeInMilliseconds - Time value in milliseconds as int
	 */
	public void sleep(int timeInMilliseconds) {
		try {
			Thread.sleep(timeInMilliseconds);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Reusable method for WebDriverWait with custom timeout
	 * @param timeInSeconds - Timeout value in seconds as int
	 * @return WebDriverWait object
	 */
	public WebDriverWait getWebDriverWait(int timeInSeconds) {
		return new WebDriverWait(driver, timeInSeconds);
	}

	@FindBy(how = How.CLASS_NAME, using = "inventory_item")
	public List<WebElement> inventoryItems;

	@FindBy(how = How.CLASS_NAME, using = "btn_inventory")
	public List<WebElement> addToCartButtons;

	@FindBy(how = How.CLASS_NAME, using = "inventory_item_price")
	public List<WebElement> itemPrices;

	@FindBy(how = How.CLASS_NAME, using = "shopping_cart_badge")
	public WebElement cartBadge;

	@FindBy(how = How.CLASS_NAME, using = "shopping_cart_link")
	public WebElement cartLink;

	@FindBy(how = How.CLASS_NAME, using = "cart_item")
	public List<WebElement> cartItems;

	@FindBy(how = How.CLASS_NAME, using = "btn_secondary")
	public List<WebElement> removeButtons;

	@FindBy(how = How.ID, using = "checkout")
	public WebElement checkoutButton;

	@FindBy(how = How.ID, using = "first-name")
	public WebElement firstNameInput;

	@FindBy(how = How.ID, using = "last-name")
	public WebElement lastNameInput;

	@FindBy(how = How.ID, using = "postal-code")
	public WebElement postalCodeInput;

	@FindBy(how = How.ID, using = "continue")
	public WebElement continueButton;

	@FindBy(how = How.CLASS_NAME, using = "summary_subtotal_label")
	public WebElement itemTotalLabel;

	@FindBy(how = How.CLASS_NAME, using = "summary_tax_label")
	public WebElement taxLabel;

	@FindBy(how = How.CLASS_NAME, using = "summary_total_label")
	public WebElement totalLabel;

	@FindBy(how = How.ID, using = "finish")
	public WebElement finishButton;

	@FindBy(how = How.CLASS_NAME, using = "complete-header")
	public WebElement orderCompleteHeader;

	@FindBy(how = How.XPATH, using = "//a[contains(@href,'twitter') or contains(@href,'x.com')]")
	public WebElement twitterIcon;

	@FindBy(how = How.XPATH, using = "//a[contains(@href,'facebook')]")
	public WebElement facebookIcon;

	@FindBy(how = How.XPATH, using = "//a[contains(@href,'linkedin')]")
	public WebElement linkedinIcon;

	@FindBy(how = How.CLASS_NAME, using = "product_sort_container")
	public WebElement sortDropdown;

	@FindBy(how = How.CLASS_NAME, using = "inventory_item_name")
	public List<WebElement> productNames;

	/**
	 * Add multiple items to cart and extract their prices
	 * @param numberOfItems - Number of items to add
	 * @return List of prices of added items
	 */
	public List<String> addItemsToCartAndGetPrices(int numberOfItems) {
		List<String> prices = new ArrayList<>();
		int itemsToAdd = Math.min(numberOfItems, addToCartButtons.size());

		for (int i = 0; i < itemsToAdd; i++) {
			// Extract price before adding to cart
			String price = itemPrices.get(i).getText();
			prices.add(price);

			// Click add to cart button
			addToCartButtons.get(i).click();
			sleep(500); // Small delay between clicks
		}
		return prices;
	}

	/**
	 * Get the cart badge count
	 * @return Number of items in cart as string
	 */
	public String getCartBadgeCount() {
		try {
			return cartBadge.getText();
		} catch (NoSuchElementException e) {
			return "0"; // No badge if cart is empty
		}
	}

	/**
	 * Navigate to cart page
	 */
	public void goToCart() {
		cartLink.click();
	}

	/**
	 * Validate if items are added to cart
	 * @param expectedCount - Expected number of items in cart
	 * @return true if validation passes
	 */
	public boolean validateItemsInCart(int expectedCount) {
		goToCart();
		sleep(2000);
		return cartItems.size() == expectedCount;
	}

	/**
	 * Remove multiple items from cart
	 * @param numberOfItemsToRemove - Number of items to remove
	 * @return true if items removed successfully
	 */
	public boolean removeItemsFromCart(int numberOfItemsToRemove) {
		try {
			int itemsToRemove = Math.min(numberOfItemsToRemove, removeButtons.size());

			for (int i = 0; i < itemsToRemove; i++) {
				removeButtons.get(i).click();
				sleep(500); // Small delay between clicks
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	/**
	 * Click on Checkout button
	 */
	public void clickCheckout() {
		checkoutButton.click();
		sleep(1000);
	}

	/**
	 * Fill checkout form with customer information
	 * @param firstName - First name
	 * @param lastName - Last name
	 * @param zipCode - Postal code
	 */
	public void fillCheckoutForm(String firstName, String lastName, String zipCode) {
		firstNameInput.clear();
		firstNameInput.sendKeys(firstName);
		sleep(300);

		lastNameInput.clear();
		lastNameInput.sendKeys(lastName);
		sleep(300);

		postalCodeInput.clear();
		postalCodeInput.sendKeys(zipCode);
		sleep(300);
	}

	/**
	 * Click Continue button on checkout page
	 */
	public void clickContinue() {
		continueButton.click();
		sleep(2000);
	}

	/**
	 * Extract numeric value from price text (e.g., "$29.99" -> 29.99)
	 * @param priceText - Price text with currency symbol
	 * @return Double value of price
	 */
	private double extractPrice(String priceText) {
		return Double.parseDouble(priceText.replaceAll("[^0-9.]", ""));
	}

	/**
	 * Get item total from checkout page
	 * @return Item total as Double
	 */
	public double getItemTotal() {
		String itemTotalText = itemTotalLabel.getText();
		return extractPrice(itemTotalText);
	}

	/**
	 * Get tax from checkout page
	 * @return Tax as Double
	 */
	public double getTax() {
		String taxText = taxLabel.getText();
		return extractPrice(taxText);
	}

	/**
	 * Get total price from checkout page
	 * @return Total price as Double
	 */
	public double getTotalPrice() {
		String totalText = totalLabel.getText();
		return extractPrice(totalText);
	}

	/**
	 * Validate if total is calculated correctly (itemTotal + tax = total)
	 * @return true if calculation is correct
	 */
	public boolean validateTotalCalculation() {
		double itemTotal = getItemTotal();
		double tax = getTax();
		double total = getTotalPrice();
		double calculatedTotal = itemTotal + tax;

		// Allow small floating point differences
		return Math.abs(calculatedTotal - total) < 0.01;
	}

	/**
	 * Click on Finish button to complete the order
	 */
	public void clickFinish() {
		finishButton.click();
	}

	/**
	 * Check if order completion message is displayed
	 * @return true if "Thank you for your order" text is visible
	 */
	public boolean isOrderCompletionMessageDisplayed() {
		try {
			String headerText = orderCompleteHeader.getText();
			return headerText.contains("Thank you") || headerText.contains("thank you");
		} catch (NoSuchElementException e) {
			return false;
		}
	}

	/**
	 * Get the complete order message text
	 * @return Order completion message
	 */
	public String getOrderCompletionMessage() {
		try {
			return orderCompleteHeader.getText();
		} catch (NoSuchElementException e) {
			return "Order completion message not found";
		}
	}

	/**
	 * Click on Twitter social media icon
	 */
	public void clickTwitterIcon() {
		twitterIcon.click();
		sleep(2000);
	}

	/**
	 * Click on Facebook social media icon
	 */
	public void clickFacebookIcon() {
		facebookIcon.click();
		sleep(2000);
	}

	/**
	 * Click on LinkedIn social media icon
	 */
	public void clickLinkedInIcon() {
		linkedinIcon.click();
		sleep(2000);
	}

	/**
	 * Switch to new window/tab
	 */
	public void switchToNewWindow() {
		String originalWindow = driver.getWindowHandle();
		for (String windowHandle : driver.getWindowHandles()) {
			if (!windowHandle.equals(originalWindow)) {
				driver.switchTo().window(windowHandle);
				break;
			}
		}
	}

	/**
	 * Switch back to original window
	 */
	public void switchToOriginalWindow() {
		String originalWindow = driver.getWindowHandle();
		for (String windowHandle : driver.getWindowHandles()) {
			if (!windowHandle.equals(originalWindow)) {
				driver.switchTo().window(windowHandle);
				break;
			}
		}
		// Actually switch back to original
		for (String windowHandle : driver.getWindowHandles()) {
			if (windowHandle.equals(originalWindow)) {
				driver.switchTo().window(windowHandle);
				break;
			}
		}
	}

	/**
	 * Verify Twitter redirection
	 * @param test - ExtentTest object for logging
	 * @return true if redirected to Twitter
	 */
	public boolean verifyTwitterRedirection(com.aventstack.extentreports.ExtentTest test) {
		String originalWindow = driver.getWindowHandle();
		clickTwitterIcon();
		switchToNewWindow();
		sleep(20000); // Wait 20 seconds on external platform
		String currentUrl = driver.getCurrentUrl();
		String pageTitle = driver.getTitle();
		boolean isTwitter = currentUrl.contains("twitter.com") || currentUrl.contains("x.com") || pageTitle.toLowerCase().contains("twitter");
		// Take screenshot before closing
		String screenshotPath = takeScreenshot("Twitter");
		if (screenshotPath != null) {
			try {
				test.info("Twitter Page", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
			} catch (IOException e) {
				test.info("Twitter Page - Screenshot captured but failed to attach to report");
			}
		}
		driver.close(); // Close the external tab
		driver.switchTo().window(originalWindow); // Return to SauceDemo
		return isTwitter;
	}

	/**
	 * Verify Facebook redirection
	 * @param test - ExtentTest object for logging
	 * @return true if redirected to Facebook
	 */
	public boolean verifyFacebookRedirection(com.aventstack.extentreports.ExtentTest test) {
		String originalWindow = driver.getWindowHandle();
		clickFacebookIcon();
		switchToNewWindow();
		sleep(20000); // Wait 20 seconds on external platform
		String currentUrl = driver.getCurrentUrl();
		String pageTitle = driver.getTitle();
		boolean isFacebook = currentUrl.contains("facebook.com") || pageTitle.toLowerCase().contains("facebook");
		// Take screenshot before closing
		String screenshotPath = takeScreenshot("Facebook");
		if (screenshotPath != null) {
			try {
				test.info("Facebook Page", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
			} catch (IOException e) {
				test.info("Facebook Page - Screenshot captured but failed to attach to report");
			}
		}
		driver.close(); // Close the external tab
		driver.switchTo().window(originalWindow); // Return to SauceDemo
		return isFacebook;
	}

	/**
	 * Verify LinkedIn redirection
	 * @param test - ExtentTest object for logging
	 * @return true if redirected to LinkedIn
	 */
	public boolean verifyLinkedInRedirection(com.aventstack.extentreports.ExtentTest test) {
		String originalWindow = driver.getWindowHandle();
		clickLinkedInIcon();
		switchToNewWindow();
		sleep(20000); // Wait 20 seconds on external platform
		String currentUrl = driver.getCurrentUrl();
		String pageTitle = driver.getTitle();
		boolean isLinkedIn = currentUrl.contains("linkedin.com") || pageTitle.toLowerCase().contains("linkedin");
		// Take screenshot before closing
		String screenshotPath = takeScreenshot("LinkedIn");
		if (screenshotPath != null) {
			try {
				test.info("LinkedIn Page", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
			} catch (IOException e) {
				test.info("LinkedIn Page - Screenshot captured but failed to attach to report");
			}
		}
		driver.close(); // Close the external tab
		driver.switchTo().window(originalWindow); // Return to SauceDemo
		return isLinkedIn;
	}

	/**
	 * Get current date and time for screenshot naming
	 * @return formatted date time string
	 */
	private String getCurrentDateTime() {
		return "TestResults" + java.time.LocalDateTime.now().toString().replace(":", "").replace("-", "").replace(".", "");
	}

	/**
	 * Take screenshot and return the file path
	 * @param screenshotName - Name for the screenshot file
	 * @return Path to the screenshot file
	 */
	public String takeScreenshot(String screenshotName) {
		try {
			TakesScreenshot ts = (TakesScreenshot) driver;
			File source = ts.getScreenshotAs(OutputType.FILE);
			String destination = System.getProperty("user.dir") + "/Reports/Screenshots/" + getCurrentDateTime() + "_" + screenshotName + ".png";
			File destFile = new File(destination);
			org.apache.commons.io.FileUtils.copyFile(source, destFile);
			return destination;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	/**
	 * Select a sort option from the dropdown
	 * @param option - The visible text of the sort option
	 */
	public void selectSortOption(String option) {
		Select select = new Select(sortDropdown);
		select.selectByVisibleText(option);
		sleep(2000); // Wait for sorting to apply
	}

	/**
	 * Get list of product names in current order
	 * @return List of product names
	 */
	public List<String> getProductNames() {
		List<String> names = new ArrayList<>();
		for (WebElement nameElement : productNames) {
			names.add(nameElement.getText());
		}
		return names;
	}

	/**
	 * Get list of product prices in current order
	 * @return List of product prices as doubles
	 */
	public List<Double> getProductPrices() {
		List<Double> prices = new ArrayList<>();
		for (WebElement priceElement : itemPrices) {
			prices.add(extractPrice(priceElement.getText()));
		}
		return prices;
	}

	/**
	 * Validate if products are sorted by name A to Z
	 * @return true if sorted correctly
	 */
	public boolean validateNameSortAZ() {
		List<String> currentNames = getProductNames();
		List<String> sortedNames = new ArrayList<>(currentNames);
		Collections.sort(sortedNames);
		return currentNames.equals(sortedNames);
	}

	/**
	 * Validate if products are sorted by name Z to A
	 * @return true if sorted correctly
	 */
	public boolean validateNameSortZA() {
		List<String> currentNames = getProductNames();
		List<String> sortedNames = new ArrayList<>(currentNames);
		Collections.sort(sortedNames, Collections.reverseOrder());
		return currentNames.equals(sortedNames);
	}

	/**
	 * Validate if products are sorted by price low to high
	 * @return true if sorted correctly
	 */
	public boolean validatePriceSortLowToHigh() {
		List<Double> currentPrices = getProductPrices();
		List<Double> sortedPrices = new ArrayList<>(currentPrices);
		Collections.sort(sortedPrices);
		return currentPrices.equals(sortedPrices);
	}

	/**
	 * Validate if products are sorted by price high to low
	 * @return true if sorted correctly
	 */
	public boolean validatePriceSortHighToLow() {
		List<Double> currentPrices = getProductPrices();
		List<Double> sortedPrices = new ArrayList<>(currentPrices);
		Collections.sort(sortedPrices, Collections.reverseOrder());
		return currentPrices.equals(sortedPrices);
	}
}
