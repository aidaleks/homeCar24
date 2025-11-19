package com.homeCar24.applyForm.wizardPages;

import com.homeCar24.homePage.HomePage;
import com.homeCar24.utils.Waits;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import static com.homeCar24.utils.JavaScriptUtility.clickJS;
import static com.homeCar24.utils.JavaScriptUtility.scrollToElementJS;
import static com.homeCar24.utils.Waits.fluentWaitUntilVisible;

public class AutofocusVehicle2Tab extends HomePage {
    // Reusable dropdown button locator with dynamic label
    private By vehicleDropdownButton(String labelText) {
        return By.xpath(String.format("//label[normalize-space(text())='%s']//following::button[contains(@class,'form-select')]", labelText));
    }
    private String vehicleOptionXpath = "//button[contains(@class,'dropdown-item') and normalize-space(text())='%s']";
    private By nextButton = By.xpath("//button[@type='submit']");

    public void selectDropdownOption(String labelText, String optionText) {
        scrollToElementJS(nextButton);
        WebElement dropdownButton = Waits.waitForClickable(vehicleDropdownButton(labelText));
        dropdownButton.click();
        By optionLocator = By.xpath(String.format(vehicleOptionXpath, optionText));
        fluentWaitUntilVisible(2, optionLocator);
        WebElement option = Waits.waitForClickable(optionLocator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", option);
        option.click();
    }

    public void selectBrand(String labelTextBrand, String brandName) {
        selectDropdownOption(labelTextBrand, brandName);
    }

    public void selectYear(String labelTextYear, String year){
        selectDropdownOption(labelTextYear, year);
    }

    public void selectMonth(String labelTextYear, String month){
        selectDropdownOption(labelTextYear, month);
    }

    public void selectModel(String labelTextModel, String model){
        selectDropdownOption(labelTextModel, model);
    }

    public void selectSubModel(String labelTextSubModel, String subModel){
        selectDropdownOption(labelTextSubModel, subModel);
    }

    public void selectConstruction(String labelTextConstruction, String construction){
        selectDropdownOption(labelTextConstruction, construction);
    }

    public void selectEngine(String labelTextEngine, String engine){
        selectDropdownOption(labelTextEngine, engine);
    }

    public void selectSpecialEdition(String labelTextSpecialEdition, String specialEdition){
        selectDropdownOption(labelTextSpecialEdition, specialEdition);
    }

    public Object goToAutofocusVehicle3Tab() {
        scrollToElementJS(nextButton);
        clickJS(nextButton);
        return new AutofocusVehicle3Tab();
    }
}
