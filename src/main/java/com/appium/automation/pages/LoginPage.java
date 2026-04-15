package com.appium.automation.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;

public class LoginPage {
    AppiumDriver driver;

    // Constructor to initialize elements
    public LoginPage(AppiumDriver driver) {
        this.driver = driver;
      //  PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    // Locators
    @AndroidFindBy(accessibility = "username-field")
    private WebElement usernameInput;

    @AndroidFindBy(accessibility = "password-field")
    private WebElement passwordInput;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='LOGIN']")
    private WebElement loginButton;

    // Actions
    public void enterUsername(String user) {
        usernameInput.sendKeys(user);
    }

    public void enterPassword(String pass) {
        passwordInput.sendKeys(pass);
    }

    public void clickLogin() {
        loginButton.click();
    }
}