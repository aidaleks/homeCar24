package com.homeCar24.applyForm.wizardPages;

import com.homeCar24.homePage.HomePage;
import com.homeCar24.utils.Waits;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import static com.homeCar24.utils.JavaScriptUtility.clickJS;
import static com.homeCar24.utils.JavaScriptUtility.scrollToElementJS;
import static com.homeCar24.utils.Waits.fluentWaitUntilVisible;

public class WizardBasePage extends HomePage {

    private By nextButton = By.xpath("//button[@type='submit']");
    private By tabName = By.xpath("//*[@id='title']/div/div/a[1]");
    // Reusable dropdown button locator with dynamic label
    private By vehicleDropdownButton(String labelText) {
        return By.xpath(String.format("//label[normalize-space(text())='%s']//following::button[contains(@class,'form-select')]", labelText));
    }
    private String vehicleOptionXpath = "//button[contains(@class,'dropdown-item') and normalize-space(text())='%s']";


    @Step("Select option \"{optionText}\" for \"{labelText}\"")
    public void selectDropdownOption(String labelText, String optionText) {
        WebElement dropdownButton = Waits.waitForClickable(vehicleDropdownButton(labelText));
        dropdownButton.click();
        By optionLocator = By.xpath(String.format(vehicleOptionXpath, optionText));
        fluentWaitUntilVisible(2, optionLocator);
        scrollToElementJS(optionLocator);
        WebElement option = Waits.waitForClickable(optionLocator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", option);
        option.click();
    }



    @Step("Go to next wizard tab: {nextPage}")
    public <T extends WizardBasePage> T goToNextTab(Class<T> nextPage) {
        scrollToElementJS(nextButton);
        clickJS(nextButton);
        try {
            return nextPage.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            throw new RuntimeException("Failed to create next page: " + nextPage.getName(), e);
        }
    }

    @Step("Read current tab name")
    public String getTabNameText() {
        return find(tabName).getText().replaceAll("\\s+", " ").trim();
    }
}
