package appium.automation.testutils;

import java.awt.Point;
import java.util.Collections;

import javax.sound.midi.Sequence;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;

import io.appium.java_client.AppiumDriver;

public class TestUtil {

	private AppiumDriver driver1;

	// 1. Swipe or Scroll (Directional)

	/*
	public void swipe(int startX, int startY, int endX, int endY) {
		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
	Sequence sequence = new Sequence(finger, 1);

		sequence.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
		sequence.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		sequence.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), endX, endY));
		sequence.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		private AppiumDriver driver;

		public TestUtil(AppiumDriver driver) {
			this.driver1 = driver;
		}

		driver.perform(Collections.singletonList(sequence));


		// 2. Long Press
		public void longPress(WebElement element) {
			Point location = element.getLocation();
			PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
			Sequence sequence = new Sequence(finger, 1);

			sequence.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), location.x, location.y));
			sequence.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
			sequence.addAction(new Pause(finger, Duration.ofSeconds(2)));
			sequence.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

			driver1.perform(Collections.singletonList(sequence));
		}

		//3. Scroll to text
		public void scrollToText(String text) {
			driver1.findElement(AppiumBy.androidUIAutomator(
					"new UiScrollable(new UiSelector().scrollable(true))" +
							".scrollIntoView(new UiSelector().text(\"" + text + "\"))"
					));

	}*/
}