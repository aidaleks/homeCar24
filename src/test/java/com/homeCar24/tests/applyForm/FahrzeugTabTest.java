package com.homeCar24.tests.applyForm;


import com.homeCar24.homePage.HomePage;
import com.homeCar24.tests.BaseTest;
import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.annotations.Test;

@Epic("HomeCar24")
@Feature("Fahrzeug Tab")
public class FahrzeugTabTest extends BaseTest {

    @Test(description = "Open FahrzeugTab, select vehicle type and press next button")
    @Story("Fahrzeug Tab Navigation")
    @Severity(SeverityLevel.CRITICAL)
    public void openFahrzeugTab_selectVehicleType_pressNext() {
        Allure.step("Navigate to Sell Wizard First Page");
        HomePage firstPage = homePage.goToAutofocusVehicle1Tab();


    }
}

