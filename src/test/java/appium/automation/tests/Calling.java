package appium.automation.tests;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.touch.TapOptions;
import io.appium.java_client.touch.offset.ElementOption;

public class Calling {
	public static void main(String[] args) throws MalformedURLException, InterruptedException {

		

		UiAutomator2Options Options = new UiAutomator2Options();
		Options.setDeviceName("IQOO Z3 5G");
		Options.setPlatformName("Android");
		Options.setPlatformVersion("13"); 
		Options.setUdid("1363192965000NC");
		Options.setUnlockType("pattern");
		Options.setUnlockKey("1489");

		Options.setAppPackage("com.android.dialer");
		Options.setAppActivity("com.android.dialer.TwelveKeyDialer");
		
		URL url = new URL("http://127.0.0.1:4723/");

		AndroidDriver driver = new AndroidDriver(url,Options);

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); // if execution is very slow this line useful

	//	driver.findElement(By.id("com.android.dialer:id/fab")).click();

		//=======================================================================
		
		driver.findElement(By.xpath("(//*[@resource-id='com.android.dialer:id/text_1'])[9]")).click();
		driver.findElement(By.xpath("(//*[@resource-id='com.android.dialer:id/text_1'])[5]")).click();
		driver.findElement(By.xpath("(//*[@resource-id='com.android.dialer:id/text_1'])[5]")).click();
		driver.findElement(By.xpath("(//*[@resource-id='com.android.dialer:id/text_1'])[11]")).click();
		driver.findElement(By.xpath("(//*[@resource-id='com.android.dialer:id/text_1'])[11]")).click();
		driver.findElement(By.xpath("(//*[@resource-id='com.android.dialer:id/text_1'])[7]")).click();
		driver.findElement(By.xpath("(//*[@resource-id='com.android.dialer:id/text_1'])[3]")).click();
		driver.findElement(By.xpath("(//*[@resource-id='com.android.dialer:id/text_1'])[4]")).click();
		driver.findElement(By.xpath("(//*[@resource-id='com.android.dialer:id/text_1'])[9]")).click();
		driver.findElement(By.xpath("(//*[@resource-id='com.android.dialer:id/text_1'])[11]")).click();
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//android.widget.LinearLayout[@content-desc=\"Dial\"]")).click();
		
		Thread.sleep(60000);
		
		driver.findElement(By.id("com.android.incallui:id/end_button")).click(); 
		
 
	
//******************************************************************************

//				dialNumber(driver, "9550073498");
//		  
//				driver.findElement(
//						By.id("com.android.dialer:id/dialpad_floating_action_button")
//						).click();
//			}
//			public static void dialNumber(AndroidDriver driver, String number) {
//				for (char digit : number.toCharArray()) {
//					driver.findElement(
//							By.xpath("//*[@text='" + digit + "']")
//							).click();
//				}

//****************************************************************************
	//driver.quit();
		
		
	}
}
