package com.framework.stepdefinitions;

import com.framework.constants.AppConstants;
import com.framework.pages.InventoryPage;
import io.cucumber.java.en.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * InventorySteps — Step definitions for product inventory scenarios.
 *
 * @author  Farhan Hameed
 * @version 1.0.0
 */
public class InventorySteps {

    private static final Logger log = LoggerFactory.getLogger(InventorySteps.class);

    private final InventoryPage inventoryPage = new InventoryPage();

    @Given("I am on the inventory page")
    public void iAmOnTheInventoryPage() {
        inventoryPage.verifyPageLoaded();
        log.info("  Inventory page verified");
    }

    @When("I add {string} to the cart")
    public void iAddProductToTheCart(String productName) {
        inventoryPage.addProductToCartByName(productName);
        log.info("  Added to cart: {}", productName);
    }

    @When("I remove {string} from the cart via inventory")
    public void iRemoveProductFromCart(String productName) {
        inventoryPage.removeProductFromCartByName(productName);
    }

    @When("I sort the products by {string}")
    public void iSortTheProductsBy(String sortOption) {
        inventoryPage.sortProductsBy(sortOption);
    }

    @When("I click on the product {string}")
    public void iClickOnProduct(String productName) {
        inventoryPage.clickOnProduct(productName);
    }

    @When("I navigate to the shopping cart")
    public void iNavigateToTheShoppingCart() {
        inventoryPage.goToCart();
    }

    @When("I logout from the application")
    public void iLogoutFromTheApplication() {
        inventoryPage.logout();
    }

    @Then("the inventory page title should be {string}")
    public void theInventoryPageTitleShouldBe(String expectedTitle) {
        assertThat(inventoryPage.getPageTitle())
                .as("Inventory page title should be '%s'", expectedTitle)
                .isEqualTo(expectedTitle);
    }

    @Then("the cart badge count should be {int}")
    public void theCartBadgeCountShouldBe(int expectedCount) {
        int actualCount = inventoryPage.getCartBadgeCount();
        assertThat(actualCount)
                .as("Cart badge should show %d item(s)", expectedCount)
                .isEqualTo(expectedCount);
        log.info("  Cart badge count: {}", actualCount);
    }

    @Then("the cart badge should not be visible")
    public void theCartBadgeShouldNotBeVisible() {
        assertThat(inventoryPage.isCartBadgeVisible())
                .as("Cart badge should not be visible for empty cart")
                .isFalse();
    }

    @Then("the total product count should be {int}")
    public void theTotalProductCountShouldBe(int expectedCount) {
        int actualCount = inventoryPage.getTotalProductCount();
        assertThat(actualCount)
                .as("Total product count should be %d", expectedCount)
                .isEqualTo(expectedCount);
    }

    @Then("the products should be sorted alphabetically A to Z")
    public void theProductsShouldBeSortedAlphabeticallyAToZ() {
        List<String> productNames = inventoryPage.getAllProductNames();
        List<String> sortedNames  = productNames.stream().sorted().toList();
        assertThat(productNames)
                .as("Products should be sorted A to Z")
                .isEqualTo(sortedNames);
        log.info("  Products verified as sorted A→Z: {}", productNames);
    }

    @Then("the products should be sorted alphabetically Z to A")
    public void theProductsShouldBeSortedAlphabeticallyZToA() {
        List<String> productNames = inventoryPage.getAllProductNames();
        List<String> sortedNames  = productNames.stream()
                .sorted(java.util.Comparator.reverseOrder()).toList();
        assertThat(productNames)
                .as("Products should be sorted Z to A")
                .isEqualTo(sortedNames);
    }

    @Then("the products should be sorted by price low to high")
    public void theProductsShouldBeSortedByPriceLowToHigh() {
        List<Double> prices = inventoryPage.getAllProductPrices();
        List<Double> sorted = prices.stream().sorted().toList();
        assertThat(prices)
                .as("Products should be sorted by price (low to high)")
                .isEqualTo(sorted);
        log.info("  Products verified sorted by price ascending: {}", prices);
    }

    @Then("the products should be sorted by price high to low")
    public void theProductsShouldBeSortedByPriceHighToLow() {
        List<Double> prices = inventoryPage.getAllProductPrices();
        List<Double> sorted = prices.stream()
                .sorted(java.util.Comparator.reverseOrder()).toList();
        assertThat(prices)
                .as("Products should be sorted by price (high to low)")
                .isEqualTo(sorted);
    }

    @Then("the product {string} should be visible on the page")
    public void theProductShouldBeVisibleOnThePage(String productName) {
        assertThat(inventoryPage.isProductDisplayed(productName))
                .as("Product '%s' should be visible", productName)
                .isTrue();
    }
}
