package com.framework.stepdefinitions;

import com.framework.constants.AppConstants;
import com.framework.pages.CartPage;
import com.framework.pages.CheckoutPage;
import io.cucumber.java.en.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * CheckoutSteps — Step definitions covering cart and full checkout flow.
 *
 * @author  Farhan Hameed
 * @version 1.0.0
 */
public class CheckoutSteps {

    private static final Logger log = LoggerFactory.getLogger(CheckoutSteps.class);

    private final CartPage     cartPage     = new CartPage();
    private final CheckoutPage checkoutPage = new CheckoutPage();

    // ─────────────────── CART ────────────────────────────────────

    @Given("I am on the cart page")
    public void iAmOnTheCartPage() {
        cartPage.verifyPageLoaded();
    }

    @Then("the cart should contain {string}")
    public void theCartShouldContain(String itemName) {
        assertThat(cartPage.isItemInCart(itemName))
                .as("Cart should contain item: %s", itemName)
                .isTrue();
        log.info("  Cart contains: {}", itemName);
    }

    @Then("the cart should have {int} item(s)")
    public void theCartShouldHaveItems(int expectedCount) {
        assertThat(cartPage.getCartItemCount())
                .as("Cart should have %d item(s)", expectedCount)
                .isEqualTo(expectedCount);
    }

    @Then("the cart should be empty")
    public void theCartShouldBeEmpty() {
        assertThat(cartPage.isCartEmpty())
                .as("Cart should be empty")
                .isTrue();
    }

    @When("I remove {string} from the cart")
    public void iRemoveItemFromCart(String itemName) {
        cartPage.removeItemByName(itemName);
    }

    @When("I proceed to checkout")
    public void iProceedToCheckout() {
        cartPage.proceedToCheckout();
    }

    // ─────────────────── CHECKOUT STEP 1 ─────────────────────────

    @When("I enter checkout information with first name {string} last name {string} and postal code {string}")
    public void iEnterCheckoutInformation(String firstName, String lastName, String postalCode) {
        checkoutPage.fillCheckoutInfo(firstName, lastName, postalCode);
    }

    @When("I click continue on the checkout form")
    public void iClickContinueOnCheckoutForm() {
        checkoutPage.clickContinue();
    }

    @When("I proceed through checkout with details {string} {string} {string}")
    public void iProceedThroughCheckout(String firstName, String lastName, String postalCode) {
        checkoutPage.fillCheckoutInfo(firstName, lastName, postalCode);
        checkoutPage.clickContinue();
    }

    // ─────────────────── CHECKOUT STEP 2 ─────────────────────────

    @When("I complete the order by clicking Finish")
    public void iCompleteTheOrder() {
        checkoutPage.clickFinish();
    }

    // ─────────────────── ASSERTIONS ──────────────────────────────

    @Then("I should see a checkout error {string}")
    public void iShouldSeeACheckoutError(String expectedError) {
        assertThat(checkoutPage.getErrorMessage())
                .as("Checkout error message should match")
                .contains(expectedError);
    }

    @Then("I should see the order summary")
    public void iShouldSeeTheOrderSummary() {
        assertThat(checkoutPage.isOnCheckoutStep2())
                .as("Should be on checkout overview page")
                .isTrue();
        log.info("  Order summary page displayed");
        log.info("   Total: {}", checkoutPage.getOrderTotal());
    }

    @Then("the order should be placed successfully")
    public void theOrderShouldBePlacedSuccessfully() {
        assertThat(checkoutPage.isOrderSuccessful())
                .as("Order confirmation should be displayed")
                .isTrue();

        assertThat(checkoutPage.getOrderConfirmationHeader())
                .as("Order confirmation header should say 'Thank you'")
                .contains(AppConstants.ORDER_SUCCESS_HEADER);

        log.info("  Order placed successfully!");
        log.info("   Header: {}", checkoutPage.getOrderConfirmationHeader());
    }

    @Then("the order total should be displayed")
    public void theOrderTotalShouldBeDisplayed() {
        String total = checkoutPage.getOrderTotal();
        assertThat(total)
                .as("Order total should not be empty")
                .isNotBlank();
        log.info("  Order total: {}", total);
    }
}
