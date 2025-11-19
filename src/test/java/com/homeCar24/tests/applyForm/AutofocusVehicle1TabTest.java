package com.homeCar24.tests.applyForm;

import com.homeCar24.applyForm.wizardPages.AutofocusVehicle1Tab;
import com.homeCar24.applyForm.wizardPages.AutofocusVehicle2Tab;
import com.homeCar24.tests.BaseTest;
import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("HomeCar24")
@Feature("Fahrzeug Tab")
public class AutofocusVehicle1TabTest extends BaseTest {

    @Test(description = "Open FahrzeugTab, select vehicle type and press next button")
    @Story("Fahrzeug Tab Navigation")
    @Severity(SeverityLevel.CRITICAL)
    public void openFahrzeugTab_selectVehicleType_pressNext() {
        Allure.step("Navigate to FahrzeugTab");
        AutofocusVehicle1Tab autofocusVehicle1Tab = homePage.goToAutofocusVehicle1Tab();

        Allure.step("Select vehicle type");
        autofocusVehicle1Tab.selectCarType();

        Allure.step("Press next button");
        AutofocusVehicle2Tab nextTab = autofocusVehicle1Tab.goToAutofocusVehicle2Tab();

        Allure.step("Verify navigation to next tab");
        Assert.assertNotNull(nextTab, "Should navigate to AutofocusVehicle2Tab after clicking next");
    }

    @Test(description = "Open FahrzeugTab, select specific vehicle type and press next button")
    @Story("Fahrzeug Tab Navigation")
    @Severity(SeverityLevel.NORMAL)
    public void openFahrzeugTab_selectSpecificVehicleType_pressNext() {
        Allure.step("Navigate to FahrzeugTab");
        AutofocusVehicle1Tab autofocusVehicle1Tab = homePage.goToAutofocusVehicle1Tab();

        Allure.step("Select specific vehicle type (example: 'Auto')");
        autofocusVehicle1Tab.selectCarType();

        Allure.step("Press next button");
        AutofocusVehicle2Tab nextTab = autofocusVehicle1Tab.goToAutofocusVehicle2Tab();

        Allure.step("Verify navigation to next tab");
        Assert.assertNotNull(nextTab, "Should navigate to AutofocusVehicle2Tab after clicking next");
    }

}

