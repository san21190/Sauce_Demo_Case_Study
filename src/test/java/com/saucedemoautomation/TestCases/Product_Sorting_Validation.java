package com.saucedemoautomation.TestCases;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.saucedemoautomation.Base.Base;
import com.saucedemoautomation.Pages.DemoSauce;
import org.testng.annotations.Test;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Product_Sorting_Validation extends Base {



	@Test
	public void Product_Sorting_Validation_Test() throws IOException, InterruptedException {

		//Report
		test = extent.createTest("Product Sorting Validation - Sign in");
		test.createNode("Product Sorting Validation Sign in");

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
		}catch (Exception e) {
			test.log(Status.FAIL, "Failed to log into Sauce Lab: " + e.getMessage());
		}

		// Initialize DemoSauce page object
		DemoSauce demoSauce = new DemoSauce(driver);

		// Test Name (A to Z) sorting
		test = extent.createTest("Product Sorting Validation - Name (A to Z)");
		test.createNode("Product Sorting Validation - Name (A to Z)");

		try {
			demoSauce.selectSortOption("Name (A to Z)");
			boolean isSortedAZ = demoSauce.validateNameSortAZ();
			test.log(isSortedAZ ? Status.PASS : Status.FAIL, "Products sorted by Name (A to Z): " + (isSortedAZ ? "PASS" : "FAIL"));

			// Take screenshot
			String screenshotPathAZ = demoSauce.takeScreenshot("Sort_Name_AZ");
			if (screenshotPathAZ != null) {
				try {
					test.info("Sort Name A to Z", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPathAZ).build());
				} catch (IOException e) {
					test.info("Sort Name A to Z - Screenshot captured but failed to attach to report");
				}
			}
		} catch (Exception e) {
			test.log(Status.FAIL, "Failed to validate Name (A to Z) sorting: " + e.getMessage());
		}

		// Test Name (Z to A) sorting
		test = extent.createTest("Product Sorting Validation - Name (Z to A)");
		test.createNode("Product Sorting Validation - Name (Z to A)");

		try {
			demoSauce.selectSortOption("Name (Z to A)");
			boolean isSortedZA = demoSauce.validateNameSortZA();
			test.log(isSortedZA ? Status.PASS : Status.FAIL, "Products sorted by Name (Z to A): " + (isSortedZA ? "PASS" : "FAIL"));

			// Take screenshot
			String screenshotPathZA = demoSauce.takeScreenshot("Sort_Name_ZA");
			if (screenshotPathZA != null) {
				try {
					test.info("Sort Name Z to A", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPathZA).build());
				} catch (IOException e) {
					test.info("Sort Name Z to A - Screenshot captured but failed to attach to report");
				}
			}
		} catch (Exception e) {
			test.log(Status.FAIL, "Failed to validate Name (Z to A) sorting: " + e.getMessage());
		}

		// Test Price (low to high) sorting
		test = extent.createTest("Product Sorting Validation - Price (low to high)");
		test.createNode("Product Sorting Validation - Price (low to high)");

		try {
			demoSauce.selectSortOption("Price (low to high)");
			boolean isSortedLowToHigh = demoSauce.validatePriceSortLowToHigh();
			test.log(isSortedLowToHigh ? Status.PASS : Status.FAIL, "Products sorted by Price (low to high): " + (isSortedLowToHigh ? "PASS" : "FAIL"));

			// Take screenshot
			String screenshotPathLowToHigh = demoSauce.takeScreenshot("Sort_Price_Low_High");
			if (screenshotPathLowToHigh != null) {
				try {
					test.info("Sort Price Low to High", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPathLowToHigh).build());
				} catch (IOException e) {
					test.info("Sort Price Low to High - Screenshot captured but failed to attach to report");
				}
			}
		} catch (Exception e) {
			test.log(Status.FAIL, "Failed to validate Price (low to high) sorting: " + e.getMessage());
		}

		// Test Price (high to low) sorting
		test = extent.createTest("Product Sorting Validation - Price (high to low)");
		test.createNode("Product Sorting Validation - Price (high to low)");

		try {
			demoSauce.selectSortOption("Price (high to low)");
			boolean isSortedHighToLow = demoSauce.validatePriceSortHighToLow();
			test.log(isSortedHighToLow ? Status.PASS : Status.FAIL, "Products sorted by Price (high to low): " + (isSortedHighToLow ? "PASS" : "FAIL"));

			// Take screenshot
			String screenshotPathHighToLow = demoSauce.takeScreenshot("Sort_Price_High_Low");
			if (screenshotPathHighToLow != null) {
				try {
					test.info("Sort Price High to Low", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPathHighToLow).build());
				} catch (IOException e) {
					test.info("Sort Price High to Low - Screenshot captured but failed to attach to report");
				}
			}
		} catch (Exception e) {
			test.log(Status.FAIL, "Failed to validate Price (high to low) sorting: " + e.getMessage());
		}
	}
}
