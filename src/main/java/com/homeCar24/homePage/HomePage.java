package com.homeCar24.homePage;

import com.homeCar24.BasePage;
import com.homeCar24.applyForm.wizardPages.AutofocusVehicle1Tab;
import com.homeCar24.utils.Waits;
import org.openqa.selenium.By;

public class HomePage extends BasePage {

    private By sellCarButton = By.cssSelector(".ms-0.ms-xl-8.ms-auto.mb-2");


    public AutofocusVehicle1Tab goToAutofocusVehicle1Tab() {
        Waits.waitForClickable(sellCarButton);
        click(sellCarButton);
        return new AutofocusVehicle1Tab();
    }



}
