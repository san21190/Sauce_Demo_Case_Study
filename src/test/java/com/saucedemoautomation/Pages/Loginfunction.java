package com.saucedemoautomation.Pages;

import com.aventstack.extentreports.ExtentTest;

import junit.framework.Assert;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import java.io.IOException;

import static com.zifautomation.Listeners.ExtentReportListener.captureScreenShot;
import static org.testng.Assert.assertTrue;

public class Loginfunction
{
	WebDriver driver;

	public Loginfunction(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(how= How.XPATH,using="//input[@id='user-name']")
	public WebElement UserName;

	@FindBy(how=How.XPATH,using="//input[@id='password']")
	public WebElement Password;

	@FindBy(how=How.XPATH,using="//input[@id='login-button']")
	public WebElement LoginButton;



	public void Enterthecredentials(String username,String password) throws IOException, InterruptedException {
		//driver.navigate().refresh();
		Thread.sleep(2000);
		UserName.sendKeys(username);
		Thread.sleep(2000);
		Password.sendKeys(password);
		Thread.sleep(2000);
		LoginButton.click();
		Thread.sleep(2000);

	}



	}





