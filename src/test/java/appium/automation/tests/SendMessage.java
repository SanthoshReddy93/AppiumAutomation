package appium.automation.tests;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class SendMessage {

	public static void main(String[] args) throws MalformedURLException, InterruptedException {



		UiAutomator2Options Options = new UiAutomator2Options();

		Options.setDeviceName("IQOO Z3 5G");
		Options.setPlatformName("Android");
		Options.setPlatformVersion("13"); 
		Options.setUdid("1363192965000NC");
		Options.setUnlockType("pattern");
		Options.setUnlockKey("1489");


		Options.setAppPackage("com.android.mms");
		Options.setAppActivity("com.android.mms.ui.ConversationList");

		URL url = new URL("http://127.0.0.1:4723/");

		AndroidDriver driver = new AndroidDriver(url,Options);

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); // if execution is very slow this line useful


		//  com.android.mms:id/embedded_text_editor     == send message 

		driver.findElement(By.id("com.android.permissioncontroller:id/permission_allow_button")).click();
		driver.findElement(By.xpath("//android.widget.ImageButton[@content-desc=\"New message\"]")).click();

		Thread.sleep(3000);

		WebElement textArea = driver.findElement(By.id("com.android.mms:id/embedded_text_editor"));
		textArea.sendKeys("Hello world");

		Thread.sleep(3000);		

		driver.findElement(By.id("com.android.mms:id/send_button")).click();

		Thread.sleep(3000);
		//driver.findElement


		driver.quit();

	}

}
