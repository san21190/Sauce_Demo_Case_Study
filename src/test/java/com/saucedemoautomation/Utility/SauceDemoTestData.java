package com.saucedemoautomation.Utility;

/**
 * SauceDemoTestData contains test data constants for SauceDemo test scenarios
 */
public class SauceDemoTestData {

    // Login Credentials
    public static final String VALID_USERNAME = "standard_user";
    public static final String VALID_PASSWORD = "secret_sauce";
    public static final String INVALID_USERNAME = "invalid_user";
    public static final String INVALID_PASSWORD = "invalid_password";
    public static final String LOCKED_OUT_USER = "locked_out_user";

    // Application URL
    public static final String SAUCEDEMO_URL = "https://www.saucedemo.com/";

    // Checkout Information
    public static final String FIRST_NAME = "John";
    public static final String LAST_NAME = "Doe";
    public static final String POSTAL_CODE = "12345";

    // Products for testing
    public static final String PRODUCT_1 = "Sauce Labs Backpack";
    public static final String PRODUCT_2 = "Sauce Labs Bike Light";
    public static final String PRODUCT_3 = "Sauce Labs Bolt T-Shirt";
    public static final String PRODUCT_4 = "Sauce Labs Fleece Jacket";
    public static final String PRODUCT_5 = "Sauce Labs Onesie";
    public static final String PRODUCT_6 = "Test.allTheThings() T-Shirt (Red)";

    // Browser information
    public static final String CHROME_BROWSER = "Chrome";
    public static final String FIREFOX_BROWSER = "Firefox";

    // Wait timeouts (in seconds)
    public static final int DEFAULT_WAIT_TIME = 15;
    public static final int SHORT_WAIT_TIME = 5;
    public static final int LONG_WAIT_TIME = 30;
}

