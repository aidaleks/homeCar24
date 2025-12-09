package com.homeCar24;

import com.homeCar24.core.DriverManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BasePage {
    protected WebDriver driver;

    // Constructor fetches the driver from DriverManager for current thread
    public BasePage() {
        this.driver = DriverManager.getDriver();
    }

    @Step("Find element: {locator}")
    protected WebElement find(By locator){
        return driver.findElement(locator);
    }

    @Step("Type text \"{text}\" into element: {locator}")
    protected void set(By locator, String text){
        find(locator).clear();
        find(locator).sendKeys(text);
    }

    @Step("Click element: {locator}")
    protected void click(By locator){
        find(locator).click();
    }
}
