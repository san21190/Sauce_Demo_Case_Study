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

public class Social_Media_Icon_Redirection_Validation extends Base {



	@Test
	public void Social_Media_Icon_Redirection_Validation () throws IOException, InterruptedException {

		//Report
		test = extent.createTest("Social Media Icon Redirection Validation - Sign in");
		test.createNode("Social Media Icon Redirection Validation -  Sign in");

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

		new DemoSauce(driver).getWebDriverWait(10);


		//Report
		test = extent.createTest("Social Media Icon Redirection Validation");
		test.createNode("Social Media Icon Redirection Validation");

		try {
			DemoSauce demoSauce = new DemoSauce(driver);

			// Verify Twitter icon redirection
			if (demoSauce.verifyTwitterRedirection(test)) {
				test.log(Status.PASS, "Twitter icon successfully redirects to Twitter/X platform");
			} else {
				test.log(Status.FAIL, "Twitter icon redirection failed");
			}

			// Verify Facebook icon redirection
			if (demoSauce.verifyFacebookRedirection(test)) {
				test.log(Status.PASS, "Facebook icon successfully redirects to Facebook platform");
			} else {
				test.log(Status.FAIL, "Facebook icon redirection failed");
			}

			// Verify LinkedIn icon redirection
			if (demoSauce.verifyLinkedInRedirection(test)) {
				test.log(Status.PASS, "LinkedIn icon successfully redirects to LinkedIn platform");
			} else {
				test.log(Status.FAIL, "LinkedIn icon redirection failed");
			}

			test.info("Social Media Validation Complete", MediaEntityBuilder.createScreenCaptureFromPath(captureScreenShot(driver)).build());

		} catch (Exception e) {
			test.log(Status.FAIL, "Failed during social media icon validation: " + e.getMessage());
		}

	}
}
