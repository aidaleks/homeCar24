package com.homeCar24.tests.applyForm;

import com.homeCar24.tests.BaseTest;
import org.testng.annotations.Test;

public class WizardFullFlowTest extends BaseTest {

    @Test(description = "Create new car")
    public void wizardFullFlowTest() throws InterruptedException {
        var firstPage = homePage.goToAutofocusVehicle1Tab();
        Thread.sleep(1000);
        firstPage.selectCarType();
        Thread.sleep(1000);
        var secondPage = firstPage.goToAutofocusVehicle2Tab();
        Thread.sleep(1000);
        secondPage.selectBrand("Marke", "Audi");
        secondPage.selectYear("Erstzulassung - Jahr", "2024");
        secondPage.selectMonth("Erstzulassung - Monat","Januar");
        secondPage.selectModel("Modell", "A1");
        Thread.sleep(1000);
        secondPage.selectSubModel("Untermodell", "Modell ab 2018 (Sportback)");
        secondPage.selectConstruction("Aufbau","Limousine 5-Türer");
        secondPage.selectEngine("Motor","BENZIN, 1498 ccm, 4 Zylinder, 110 KW / 150 PS");
        secondPage.selectSpecialEdition("Sondermodell", "advanced");
        var thirdPage = secondPage.goToAutofocusVehicle3Tab();
        Thread.sleep(5000);
//        var thirdPage = secondPage.goToAutofocusVehicle3Tab();
//        Thread.sleep(1000);
       





    }
}
