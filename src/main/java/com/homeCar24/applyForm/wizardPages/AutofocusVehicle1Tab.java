package com.homeCar24.applyForm.wizardPages;

import com.homeCar24.utils.Waits;
import org.openqa.selenium.By;
import com.homeCar24.homePage.HomePage;
import static com.homeCar24.utils.JavaScriptUtility.clickJS;
import static com.homeCar24.utils.JavaScriptUtility.scrollToElementJS;


public class AutofocusVehicle1Tab extends HomePage {

    private By tabName = By.cssSelector(".mb-1 btn bg-info btn-sm");
    private By carType = By.xpath("//section[@id='liveWire']//p[contains(text(),'PKW')]");
    private By nextButton = By.xpath("//button[@type='submit']");

	public String getTabNameText() {
		return find(tabName).getText();
	}

	public void selectCarType() {
		scrollToElementJS(carType);
		com.homeCar24.utils.Waits.waitForClickable(carType);
		clickJS(carType);
	}


public AutofocusVehicle2Tab goToAutofocusVehicle2Tab(){

    scrollToElementJS(nextButton);
	Waits.waitForClickable(nextButton);
    clickJS(nextButton);
    return new AutofocusVehicle2Tab();
}






}
