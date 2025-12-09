package com.homeCar24.applyForm.wizardPages;

import io.qameta.allure.Step;

public class AutofocusVehicle2Tab extends WizardBasePage {


    @Step("Select brand \"{brandName}\"")
    public void selectBrand(String labelTextBrand, String brandName) {
        selectDropdownOption(labelTextBrand, brandName);
    }

    @Step("Select year \"{year}\"")
    public void selectYear(String labelTextYear, String year){
        selectDropdownOption(labelTextYear, year);
    }

    @Step("Select month \"{month}\"")
    public void selectMonth(String labelTextYear, String month){
        selectDropdownOption(labelTextYear, month);
    }

    @Step("Select model \"{model}\"")
    public void selectModel(String labelTextModel, String model){
        selectDropdownOption(labelTextModel, model);
    }

    @Step("Select sub-model \"{subModel}\"")
    public void selectSubModel(String labelTextSubModel, String subModel){
        selectDropdownOption(labelTextSubModel, subModel);
    }

    @Step("Select construction \"{construction}\"")
    public void selectConstruction(String labelTextConstruction, String construction){
        selectDropdownOption(labelTextConstruction, construction);
    }

    @Step("Select engine \"{engine}\"")
    public void selectEngine(String labelTextEngine, String engine){
        selectDropdownOption(labelTextEngine, engine);
    }

    @Step("Select special edition \"{specialEdition}\"")
    public void selectSpecialEdition(String labelTextSpecialEdition, String specialEdition){
        selectDropdownOption(labelTextSpecialEdition, specialEdition);
    }

    @Step("Navigate to Angebot tab (step 3)")
    public AutofocusVehicle3Tab goToAutofocusVehicle3Tab() {
        return goToNextTab(AutofocusVehicle3Tab.class);
    }


}
