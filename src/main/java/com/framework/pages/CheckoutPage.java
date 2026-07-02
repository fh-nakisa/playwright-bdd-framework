package com.framework.pages;

import io.qameta.allure.Step;

/**
 * CheckoutPage — Page Object for the entire Checkout flow (Step 1 → Step 2 → Complete).
 *
 * @author  Farhan Hameed
 * @version 1.0.0
 */
public class CheckoutPage extends BasePage {

    // ─────────────────── LOCATORS — STEP 1 (Info) ────────────────
    private static final String FIRST_NAME_INPUT  = "[data-test='firstName']";
    private static final String LAST_NAME_INPUT   = "[data-test='lastName']";
    private static final String POSTAL_CODE_INPUT = "[data-test='postalCode']";
    private static final String CONTINUE_BUTTON   = "[data-test='continue']";
    private static final String CANCEL_BUTTON     = "[data-test='cancel']";
    private static final String ERROR_MESSAGE      = "[data-test='error']";

    // ─────────────────── LOCATORS — STEP 2 (Overview) ────────────
    private static final String SUMMARY_SUBTOTAL   = ".summary_subtotal_label";
    private static final String SUMMARY_TAX        = ".summary_tax_label";
    private static final String SUMMARY_TOTAL      = ".summary_total_label";
    private static final String FINISH_BUTTON      = "[data-test='finish']";
    private static final String OVERVIEW_ITEM_NAME = ".inventory_item_name";

    // ─────────────────── LOCATORS — COMPLETE ─────────────────────
    private static final String COMPLETE_HEADER    = ".complete-header";
    private static final String COMPLETE_TEXT      = ".complete-text";
    private static final String PONY_EXPRESS_IMAGE = ".pony_express";
    private static final String BACK_HOME_BUTTON   = "[data-test='back-to-products']";

    // ─────────────────── STEP 1 ACTIONS ──────────────────────────

    @Step("Fill checkout info: {firstName} {lastName}, {postalCode}")
    public CheckoutPage fillCheckoutInfo(String firstName, String lastName, String postalCode) {
        fill(FIRST_NAME_INPUT, firstName);
        fill(LAST_NAME_INPUT,  lastName);
        fill(POSTAL_CODE_INPUT, postalCode);
        log.info("  Checkout info filled for: {} {}", firstName, lastName);
        return this;
    }

    @Step("Click Continue on checkout step 1")
    public CheckoutPage clickContinue() {
        click(CONTINUE_BUTTON);
        return this;
    }

    @Step("Cancel checkout")
    public void cancelCheckout() {
        click(CANCEL_BUTTON);
    }

    // ─────────────────── STEP 2 ACTIONS ──────────────────────────

    @Step("Complete order by clicking Finish")
    public void clickFinish() {
        click(FINISH_BUTTON);
        waitForUrl("checkout-complete");
        log.info("  Order placed successfully");
    }

    // ─────────────────── COMPLETE ACTIONS ────────────────────────

    @Step("Click Back to Products")
    public void clickBackToProducts() {
        click(BACK_HOME_BUTTON);
        waitForUrl("inventory");
    }

    // ─────────────────── VERIFICATION HELPERS ────────────────────

    public String getErrorMessage() {
        waitForVisible(ERROR_MESSAGE);
        return getText(ERROR_MESSAGE);
    }

    public boolean isErrorDisplayed() {
        return isVisible(ERROR_MESSAGE);
    }

    public String getOrderTotal() {
        waitForVisible(SUMMARY_TOTAL);
        return getText(SUMMARY_TOTAL);
    }

    public String getSubtotal() {
        return getText(SUMMARY_SUBTOTAL);
    }

    public String getTax() {
        return getText(SUMMARY_TAX);
    }

    public String getOrderConfirmationHeader() {
        waitForVisible(COMPLETE_HEADER);
        return getText(COMPLETE_HEADER);
    }

    public String getOrderConfirmationText() {
        return getText(COMPLETE_TEXT);
    }

    public boolean isOrderSuccessful() {
        return isVisible(COMPLETE_HEADER)
                && isVisible(PONY_EXPRESS_IMAGE)
                && getText(COMPLETE_HEADER).contains("Thank you");
    }

    public boolean isOnCheckoutStep1() {
        return isVisible(FIRST_NAME_INPUT);
    }

    public boolean isOnCheckoutStep2() {
        return isVisible(FINISH_BUTTON);
    }

    public boolean isOnCheckoutComplete() {
        return isVisible(COMPLETE_HEADER);
    }
}
