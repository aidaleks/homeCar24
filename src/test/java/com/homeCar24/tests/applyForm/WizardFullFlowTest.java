package com.homeCar24.tests.applyForm;

import com.homeCar24.core.JsonDataReader;
import com.homeCar24.core.dto.WizardDataDTO;
import com.homeCar24.tests.BaseTest;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;
import org.testng.Assert;
import com.homeCar24.core.JsonDataReader;
import com.homeCar24.core.dto.WizardDataDTO;

import java.util.Objects;


public class WizardFullFlowTest extends BaseTest {

    @Test(description = "Create new car")
    public void wizardFullFlowTest() throws InterruptedException {
        WizardDataDTO data = JsonDataReader.loadResource("wizardData.json", WizardDataDTO.class);

        var firstPage = homePage.goToAutofocusVehicle1Tab();
        Thread.sleep(1000);
        firstPage.selectCarType();
        Thread.sleep(1000);
        var secondPage = firstPage.goToAutofocusVehicle2Tab();
        String actualtabName = secondPage.getTabNameText();
        String expectedTabName = "1. Fahrzeug";
        Assert.assertEquals(actualtabName, expectedTabName, "Tab name should be 'Fahrzeugdaten'");
        Thread.sleep(1000);
        secondPage.selectBrand("Marke", data.getTab2().getMarke());
        secondPage.selectYear("Erstzulassung - Jahr", data.getTab2().getYear());
        secondPage.selectMonth("Erstzulassung - Monat",data.getTab2().getMonth());
        secondPage.selectModel("Modell", data.getTab2().getModel());
        Thread.sleep(1000);
        secondPage.selectSubModel("Untermodell", data.getTab2().getSubmodel());
        secondPage.selectConstruction("Aufbau", data.getTab2().getConstruction());
        secondPage.selectEngine("Motor", data.getTab2().getEngine());
        secondPage.selectSpecialEdition("Sondermodell", data.getTab2().getSpecialEdition());
        var thirdPage = secondPage.goToAutofocusVehicle3Tab();
        Thread.sleep(5000);
        //String tabName = thirdPage.getTabNameText();
        //Assertion.assertEquals(), "Fahrzeugdaten", "Tab name should be 'Angebotserstellung'");
//        var thirdPage = secondPage.goToAutofocusVehicle3Tab();
//        Thread.sleep(1000);
       





    }
}
