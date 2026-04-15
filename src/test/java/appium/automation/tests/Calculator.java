package appium.automation.tests;


import java.awt.Dimension;
import java.awt.Point;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;

import java.time.Duration;

import org.openqa.selenium.By;

import org.openqa.selenium.WebElement;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidTouchAction;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.touch.LongPressOptions;
import io.appium.java_client.touch.TapOptions;
import io.appium.java_client.touch.offset.ElementOption;

public class Calculator {

	public static void main(String[] args) throws MalformedURLException {

		URL url = new URL("http://127.0.0.1:4723/");

		UiAutomator2Options Options = new UiAutomator2Options();
		Options.setDeviceName("IQOO Z3 5G");
		Options.setPlatformName("Android");
		Options.setPlatformVersion("13"); 
		Options.setUdid("1363192965000NC");
		Options.setUnlockType("pattern");

		//		'appium:unlockType': 'pattern',
		//	    'appium:unlockKey': '1489',
		Options.setAppPackage("com.vivo.calculator");
		Options.setAppActivity("com.vivo.calculator.Calculator");

		AndroidDriver driver = new AndroidDriver(url,Options);

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0)); // if execution is very slow this line useful

	
		//install apk 
		//		AndroidDriver driver  = new AndroidDriver(url,Options); 
		//	File app = new File (""); 
		//		driver.installApp(app.getAbsolutePath());
		//	
		AndroidTouchAction touch = new AndroidTouchAction(driver);	
		//		touch.tap(TapOptions.tapOptons().withElement(ElementOption.element(one))).perform();
		//	
		//		
		//		LongPressOptions longPress = new LongPressOptions();
		//		longPress.withDuration(Duration.ofSeconds(3)).withElement(ElementOption.element(bandit));
		//		touch.longPress(longPress).release().perform();
		//		
		//	

		//Scroll
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollale(true)).scrollIntoView(new UiSelector().text(\"Lists\"))")).click();

		//Drag and Drop
		driver.findElement(AppiumBy.androidUIAutomator("UiSelector().text(\"Drag and Drop\")")).click();

		//Select the view option 
		driver.findElement(AppiumBy.androidUIAutomator("UiSelector().text(\"views\")")).click();

	
		//radio 
		WebElement dinnerRadioBtn = driver.findElement(AppiumBy.accessibilityId("button"));
		dinnerRadioBtn.click();

		//press the back button
		//driver.pressKey(new keyEvent(AndroidKey.BACK));

		//Check boxes
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))" + ".scrollIntoView(new UiSelector().text(\"System UI Modes\"))")).click();

		//click on add button 
		WebElement add = driver.findElement(AppiumBy.accessibilityId("Add"));

		//select the text option 
		WebElement textOption = driver.findElement(By.id("    "));
		textOption.click();

		//check keyboard is displayed or not 
		System.out.println(driver.isKeyboardShown());

		// Hide the keyboard
		driver.hideKeyboard();

		// Enter the text 
		WebElement textArea = driver.findElement(By.id(""));
		textArea.sendKeys("");

		// press home key
		driver.pressKey(new KeyEvent(AndroidKey.HOME));

		//press back key
		driver.pressKey(new KeyEvent(AndroidKey.BACK));

		//save the text to the clipboard
		driver.setClipboardText("add to clipboard");

		//get the clipboard text 
		String clipboardText = driver.getClipboardText();

		WebElement textArea1 =driver.findElement(By.id(""));
		textArea1.sendKeys(clipboardText);

         
		//get text method
		
		String value=driver.findElement(By.id(" ")).getText();
		System.out.println(value);
		
		
		//Swipe

		org.openqa.selenium.Dimension dimention = driver.manage().window().getSize();
		System.out.println(dimention.width); 
		System.out.println(dimention.height);

	    //Point start = new Point (int) (dimention.width*0.5), (int) (dimention.height * 0.8));
	    //Point end = new Point (int) (dimention.width*0.7), (int) (dimention.height * 0.2));

		//System.out.println("Swipe up starin point : "+ start);
		// System.out.println("Swipe up starin point : "+ end);

		
		  
		
		//driver.quit();

	}

}
