package com.homeCar24.applyForm.wizardPages;

import com.homeCar24.utils.Waits;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import static com.homeCar24.utils.JavaScriptUtility.clickJS;
import static com.homeCar24.utils.JavaScriptUtility.scrollToElementJS;


public class AutofocusVehicle1Tab extends WizardBasePage {

    private By carType = By.xpath("//section[@id='liveWire']//p[contains(text(),'PKW')]");


	@Step("Select car type")
	public void selectCarType() {
		scrollToElementJS(carType);
		Waits.waitForClickable(carType);
		clickJS(carType);
	}



	@Step("Navigate to Fahrzeug tab (step 2)")
	public AutofocusVehicle2Tab goToAutofocusVehicle2Tab() {
		return goToNextTab(AutofocusVehicle2Tab.class);
	}






}
