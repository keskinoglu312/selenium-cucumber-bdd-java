package com.keskinoglu.stepdefinitions;

import com.keskinoglu.pages.LoginPage;
import com.keskinoglu.pages.SecureAreaPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class AuthenticationSteps {
    private final LoginPage loginPage = new LoginPage();
    private final SecureAreaPage secureAreaPage = new SecureAreaPage();

    @Given("the user is on the login page")
    public void theUserIsOnTheLoginPage() {
        loginPage.open();
    }

    @When("the user logs in with username {string} and password {string}")
    public void theUserLogsInWithUsernameAndPassword(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("the user should see the secure area heading {string}")
    public void theUserShouldSeeTheSecureAreaHeading(String expectedHeading) {
        Assert.assertEquals(secureAreaPage.getHeading(), expectedHeading);
        Assert.assertTrue(secureAreaPage.getFlashMessage().contains("You logged into a secure area!"));
    }

    @Then("the user logs out and sees {string}")
    public void theUserLogsOutAndSees(String expectedMessage) {
        secureAreaPage.logout();
        Assert.assertTrue(loginPage.getFlashMessage().contains(expectedMessage));
    }

    @Then("an authentication error containing {string} should appear")
    public void anAuthenticationErrorContainingShouldAppear(String expectedError) {
        Assert.assertTrue(
                loginPage.getFlashMessage().contains(expectedError),
                "Expected error not found. Actual: " + loginPage.getFlashMessage()
        );
    }
}
