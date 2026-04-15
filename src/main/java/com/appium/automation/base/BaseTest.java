package com.appium.automation.base;

import java.net.MalformedURLException;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class BaseTest {

	
	    public static AppiumDriver driver;

	    public void setup() throws MalformedURLException {
	        UiAutomator2Options options = new UiAutomator2Options();
	        options.setDeviceName("Android Emulator")
	               .setApp("path/to/your/app.apk");

	        //driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
	    }

	    public void tearDown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	}