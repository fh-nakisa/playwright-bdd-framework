package com.framework.stepdefinitions;

import com.framework.constants.AppConstants;
import com.framework.pages.LoginPage;
import io.cucumber.java.en.*;
import io.qameta.allure.Step;
import org.assertj.core.api.SoftAssertions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * LoginSteps — Cucumber step definitions for all login-related scenarios.
 *
 * @author  Farhan Hameed
 * @version 1.0.0
 */
public class LoginSteps {

    private static final Logger log = LoggerFactory.getLogger(LoginSteps.class);

    private final LoginPage loginPage = new LoginPage();

    // ─────────────────── GIVEN ───────────────────────────────────

    @Given("I am on the login page")
    public void iAmOnTheLoginPage() {
        loginPage.open();
        assertThat(loginPage.isLoginPageDisplayed())
                .as("Login page should be displayed")
                .isTrue();
        log.info("  Verified: Login page is displayed");
    }

    @Given("I am logged in as a standard user")
    public void iAmLoggedInAsAStandardUser() {
        loginPage.open();
        loginPage.loginAsStandardUser();
        log.info("  Logged in as standard user");
    }

    // ─────────────────── WHEN ────────────────────────────────────

    @When("I enter username {string}")
    public void iEnterUsername(String username) {
        loginPage.enterUsername(username);
    }

    @When("I enter password {string}")
    public void iEnterPassword(String password) {
        loginPage.enterPassword(password);
    }

    @When("I click the login button")
    public void iClickTheLoginButton() {
        loginPage.clickLoginButton();
    }

    @When("I login with valid credentials")
    public void iLoginWithValidCredentials() {
        loginPage.loginAsStandardUser();
    }

    @When("I login with username {string} and password {string}")
    public void iLoginWithUsernameAndPassword(String username, String password) {
        loginPage.login(username, password);
    }

    @When("I submit the login form without entering any credentials")
    public void iSubmitLoginFormWithoutCredentials() {
        loginPage.clickLoginButton();
    }

    @When("I submit the login form without entering a password")
    public void iSubmitLoginFormWithoutPassword() {
        loginPage.clickLoginButton();
    }

    // ─────────────────── THEN ────────────────────────────────────

    @Then("I should be redirected to the inventory page")
    public void iShouldBeRedirectedToInventoryPage() {
        assertThat(loginPage.getCurrentUrl())
                .as("URL should contain '/inventory.html'")
                .contains(AppConstants.INVENTORY_URL);
        log.info("  Redirected to inventory page");
    }

    @Then("I should see an error message {string}")
    public void iShouldSeeAnErrorMessage(String expectedError) {
        String actualError = loginPage.getErrorMessage();
        assertThat(actualError)
                .as("Error message should match expected text")
                .contains(expectedError);
        log.info("  Error message displayed: {}", actualError);
    }

    @Then("I should remain on the login page")
    public void iShouldRemainOnTheLoginPage() {
        assertThat(loginPage.isLoginPageDisplayed())
                .as("Should still be on the login page")
                .isTrue();
    }

    @Then("the login page should display all required elements")
    public void theLoginPageShouldDisplayAllRequiredElements() {
        SoftAssertions soft = new SoftAssertions();
        soft.assertThat(loginPage.isUsernameFieldVisible())
                .as("Username field should be visible").isTrue();
        soft.assertThat(loginPage.isPasswordFieldVisible())
                .as("Password field should be visible").isTrue();
        soft.assertThat(loginPage.isLoginButtonEnabled())
                .as("Login button should be enabled").isTrue();
        soft.assertAll();
        log.info("  All login page elements verified");
    }

    @Then("the page title should be {string}")
    public void thePageTitleShouldBe(String expectedTitle) {
        assertThat(loginPage.getPageTitle())
                .as("Page title should match")
                .isEqualToIgnoringCase(expectedTitle);
    }
}
