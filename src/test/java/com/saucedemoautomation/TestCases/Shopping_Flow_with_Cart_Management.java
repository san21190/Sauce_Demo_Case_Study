package com.saucedemoautomation.TestCases;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.saucedemoautomation.Base.Base;
import com.saucedemoautomation.Pages.DemoSauce;
import org.testng.annotations.Test;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;
import java.util.Properties;

public class Shopping_Flow_with_Cart_Management extends Base {



	@Test
	public void Shopping_Flow_with_Cart_Management() throws IOException, InterruptedException {

		//Report
		test = extent.createTest("Shopping_Flow_with_Cart_Management - Sign in");
		test.createNode("Shopping_Flow_with_Cart_Management Sign in");

		// Load properties from testdata-config.properties
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream("resources/testdata-config.properties");
		prop.load(fis);
		fis.close();

		String username = prop.getProperty("saucedemo.username");
		String password = prop.getProperty("saucedemo.password");

		try
		{
			new DemoSauce(driver).getWebDriverWait(30);

		}catch (Exception e)
		{
			System.out.println("Error during sleep: " + e.getMessage());
		}


		try {

			sleep(4000);
			new com.saucedemoautomation.Pages.Loginfunction(driver).Enterthecredentials(username, password);

				test.log(Status.PASS, "Logged into Sauce Lab");
				test.info("Sauce Lab", MediaEntityBuilder.createScreenCaptureFromPath(captureScreenShot(driver)).build());

			//Report
			test = extent.createTest("Shopping_Flow_with_Cart_Management - adding Multiple items to the cart");
			test.createNode("Shopping_Flow_with_Cart_Management - adding Multiple items to the cart");


			new DemoSauce(driver).getWebDriverWait(20);

			// Add multiple items to cart and extract prices
				DemoSauce demoSauce = new DemoSauce(driver);
				int numberOfItemsToAdd = 6;
				List<String> itemPrices = demoSauce.addItemsToCartAndGetPrices(numberOfItemsToAdd);

				test.log(Status.INFO, "Added " + numberOfItemsToAdd + " items to cart. Prices: " + itemPrices.toString());

				// Validate cart badge
				String badgeCount = demoSauce.getCartBadgeCount();
				if (Integer.parseInt(badgeCount) == numberOfItemsToAdd) {
					test.log(Status.PASS, "Cart badge shows correct count: " + badgeCount);
				} else {
					test.log(Status.FAIL, "Cart badge count mismatch. Expected: " + numberOfItemsToAdd + ", Actual: " + badgeCount);
				}

				// Validate items in cart
				if (demoSauce.validateItemsInCart(numberOfItemsToAdd)) {
					test.log(Status.PASS, "All items successfully added to cart");
					test.info("Cart Page", MediaEntityBuilder.createScreenCaptureFromPath(captureScreenShot(driver)).build());
				} else {
					test.log(Status.FAIL, "Items not found in cart");
				}

			} catch (Exception e) {
				test.log(Status.FAIL, "Failed to log into Sauce Lab: " + e.getMessage());


		}


		//Report
		test = extent.createTest("Shopping_Flow_with_Cart_Management - Removing two items");
		test.createNode("Shopping_Flow_with_Cart_Management - Removing two items");

		try {
			DemoSauce demoSauce = new DemoSauce(driver);
			int numberOfItemsToRemove = 2;

			// Remove items from cart
			if (demoSauce.removeItemsFromCart(numberOfItemsToRemove)) {
				test.log(Status.INFO, "Removed " + numberOfItemsToRemove + " items from cart");
			} else {
				test.log(Status.FAIL, "Failed to remove items from cart");
			}

			sleep(10000);

			// Validate cart badge after removal
			String badgeCountAfterRemoval = demoSauce.getCartBadgeCount();
			int expectedCountAfterRemoval = 6 - numberOfItemsToRemove; // 6 items added, 2 removed = 4

			if (Integer.parseInt(badgeCountAfterRemoval) == expectedCountAfterRemoval) {
				test.log(Status.PASS, "Cart badge updated correctly after removal: " + badgeCountAfterRemoval);
			} else {
				test.log(Status.FAIL, "Cart badge count mismatch after removal. Expected: " + expectedCountAfterRemoval + ", Actual: " + badgeCountAfterRemoval);
			}

			// Validate items in cart after removal
			if (demoSauce.validateItemsInCart(expectedCountAfterRemoval)) {
				test.log(Status.PASS, "Verified " + expectedCountAfterRemoval + " items remaining in cart after removal");
				test.info("Cart Page After Removal", MediaEntityBuilder.createScreenCaptureFromPath(captureScreenShot(driver)).build());
			} else {
				test.log(Status.FAIL, "Items count mismatch in cart after removal. Expected: " + expectedCountAfterRemoval + ", Actual: " + demoSauce.cartItems.size());
			}

		} catch (Exception e) {
			test.log(Status.FAIL, "Failed during item removal: " + e.getMessage());
		}

		//Report
		test = extent.createTest("Shopping_Flow_with_Cart_Management - Checkout Process");
		test.createNode("Shopping_Flow_with_Cart_Management - Checkout Process");

		try {
			DemoSauce demoSauce = new DemoSauce(driver);

			// Click Checkout button
			demoSauce.clickCheckout();
			test.log(Status.INFO, "Clicked Checkout button");

			// Fill checkout form
			demoSauce.fillCheckoutForm("Myntra", "User", "600092");
			test.log(Status.PASS, "Checkout form filled with First Name: Myntra, Last Name: User, Zip Code: 600092");

			// Click Continue button
			demoSauce.clickContinue();
			test.log(Status.PASS, "Clicked Continue button, navigated to checkout summary page");
			test.info("Checkout Summary Page", MediaEntityBuilder.createScreenCaptureFromPath(captureScreenShot(driver)).build());

			// Extract price information
			double itemTotal = demoSauce.getItemTotal();
			double tax = demoSauce.getTax();
			double totalPrice = demoSauce.getTotalPrice();

			test.log(Status.INFO, "Item Total: $" + String.format("%.2f", itemTotal));
			test.log(Status.INFO, "Tax: $" + String.format("%.2f", tax));
			test.log(Status.INFO, "Total Price: $" + String.format("%.2f", totalPrice));

			// Validate total calculation
			if (demoSauce.validateTotalCalculation()) {
				test.log(Status.PASS, "Total calculation is VALID. Item Total ($" + String.format("%.2f", itemTotal) + ") + Tax ($" + String.format("%.2f", tax) + ") = Total ($" + String.format("%.2f", totalPrice) + ")");
			} else {
				double calculatedTotal = itemTotal + tax;
				test.log(Status.FAIL, "Total calculation is INVALID. Expected: $" + String.format("%.2f", calculatedTotal) + ", Actual: $" + String.format("%.2f", totalPrice));
			}

		} catch (Exception e) {
			test.log(Status.FAIL, "Failed during checkout: " + e.getMessage());
		}

		//Report
		test = extent.createTest("Shopping_Flow_with_Cart_Management - Placing a order");
		test.createNode("Shopping_Flow_with_Cart_Management - Placing a order");

		try {
			DemoSauce demoSauce = new DemoSauce(driver);

			// Click Finish button to complete the order
			demoSauce.clickFinish();
			test.log(Status.INFO, "Clicked Finish button to complete the order");

			// Wait for 20 seconds for order processing
			sleep(20000);
			test.log(Status.INFO, "Waited 20 seconds for order processing");

			// Verify order completion message
			if (demoSauce.isOrderCompletionMessageDisplayed()) {
				String completionMessage = demoSauce.getOrderCompletionMessage();
				test.log(Status.PASS, "Order completed successfully! Message: " + completionMessage);
				test.info("Order Completion Page", MediaEntityBuilder.createScreenCaptureFromPath(captureScreenShot(driver)).build());
			} else {
				test.log(Status.FAIL, "Order completion message not found. Order may not have been placed successfully.");
			}

		} catch (Exception e) {
			test.log(Status.FAIL, "Failed during order completion: " + e.getMessage());
		}
	}
}
