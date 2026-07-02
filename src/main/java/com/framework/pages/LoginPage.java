package com.framework.pages;

import io.qameta.allure.Step;

/**
 * LoginPage — Page Object for the SauceDemo login screen.
 *
 * @author  Farhan Hameed
 * @version 1.0.0
 */
public class LoginPage extends BasePage {

    // ─────────────────── LOCATORS ────────────────────────────────
    private static final String USERNAME_INPUT    = "#user-name";
    private static final String PASSWORD_INPUT    = "#password";
    private static final String LOGIN_BUTTON      = "#login-button";
    private static final String ERROR_MESSAGE     = "[data-test='error']";
    private static final String ERROR_CLOSE_BTN   = ".error-button";
    private static final String LOGIN_LOGO        = ".login_logo";
    private static final String LOGIN_CONTAINER   = ".login_container";
    private static final String LOGIN_CREDENTIALS = "#login_credentials";

    // ─────────────────── PAGE ACTIONS ────────────────────────────

    @Step("Open login page")
    public LoginPage open() {
        navigateToBaseUrl();
        waitForVisible(LOGIN_BUTTON);
        log.info("  Login page opened");
        return this;
    }

    @Step("Enter username: {username}")
    public LoginPage enterUsername(String username) {
        fill(USERNAME_INPUT, username);
        return this;
    }

    @Step("Enter password")
    public LoginPage enterPassword(String password) {
        fill(PASSWORD_INPUT, password);
        return this;
    }

    @Step("Click the Login button")
    public void clickLoginButton() {
        click(LOGIN_BUTTON);
        log.info("  Login button clicked");
    }

    @Step("Login with credentials: {username}")
    public void login(String username, String password) {
        enterUsername(username)
                .enterPassword(password)
                .clickLoginButton();
    }

    @Step("Login with standard user credentials")
    public void loginAsStandardUser() {
        login(config.standardUser(), config.standardPassword());
    }

    @Step("Close error message banner")
    public LoginPage closeErrorMessage() {
        if (isVisible(ERROR_CLOSE_BTN)) {
            click(ERROR_CLOSE_BTN);
        }
        return this;
    }

    // ─────────────────── VERIFICATION HELPERS ────────────────────

    public boolean isLoginPageDisplayed() {
        return isVisible(LOGIN_BUTTON) && isVisible(LOGIN_LOGO);
    }

    public String getErrorMessage() {
        waitForVisible(ERROR_MESSAGE);
        return getText(ERROR_MESSAGE);
    }

    public boolean isErrorMessageDisplayed() {
        return isVisible(ERROR_MESSAGE);
    }

    public String getUsernameFieldValue() {
        return getInputValue(USERNAME_INPUT);
    }

    public String getLoginLogoText() {
        return getText(LOGIN_LOGO);
    }

    public boolean isUsernameFieldVisible() {
        return isVisible(USERNAME_INPUT);
    }

    public boolean isPasswordFieldVisible() {
        return isVisible(PASSWORD_INPUT);
    }

    public boolean isLoginButtonEnabled() {
        return isEnabled(LOGIN_BUTTON);
    }

    public String getPageHeading() {
        return getText(LOGIN_LOGO);
    }
}
