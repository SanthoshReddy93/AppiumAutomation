package appium.automation.tests;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;


    
public class CreateContact {
	 public static void main(String[] args) throws MalformedURLException {
		 
			URL url = new URL("http://127.0.0.1:4723/");
			
			UiAutomator2Options Options = new UiAutomator2Options();
			Options.setDeviceName("IQOO Z3 5G");
			Options.setPlatformName("Android");
			Options.setPlatformVersion("13");
			Options.setUdid("1363192965000NC");
			Options.setAppPackage("com.vivo.calculator");
			Options.setAppActivity("com.vivo.calculator.Calculator");
			
			AndroidDriver driver = new AndroidDriver(url,Options);

			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0)); // if execution is very slow this line useful
			
			WebElement one = driver.findElement(By.id(""));
			
		 
		 
	 }
}
