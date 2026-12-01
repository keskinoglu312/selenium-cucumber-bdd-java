package com.keskinoglu.stepdefinitions;

import com.keskinoglu.pages.ControlsPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class UiInteractionSteps {
    private final ControlsPage controlsPage = new ControlsPage();

    @Given("the user opens the dropdown page")
    public void theUserOpensTheDropdownPage() {
        controlsPage.openDropdownPage();
    }

    @When("the user selects {string} from the dropdown")
    public void theUserSelectsFromTheDropdown(String optionText) {
        controlsPage.selectDropdownOption(optionText);
    }

    @Then("the selected dropdown option should be {string}")
    public void theSelectedDropdownOptionShouldBe(String expectedOption) {
        Assert.assertEquals(controlsPage.getSelectedDropdownOption(), expectedOption);
    }

    @Given("the user opens the JavaScript alerts page")
    public void theUserOpensTheJavaScriptAlertsPage() {
        controlsPage.openAlertsPage();
    }

    @When("the user accepts the JS Confirm alert")
    public void theUserAcceptsTheJsConfirmAlert() {
        controlsPage.triggerConfirmAlertAndAccept();
    }

    @Then("the alert result message should be {string}")
    public void theAlertResultMessageShouldBe(String expectedResult) {
        Assert.assertEquals(controlsPage.getAlertResultText(), expectedResult);
    }
}
