package com.framework.pages;

import com.microsoft.playwright.Locator;
import io.qameta.allure.Step;

import java.util.ArrayList;
import java.util.List;

/**
 * CartPage — Page Object for the Shopping Cart screen.
 *
 * @author  Farhan Hameed
 * @version 1.0.0
 */
public class CartPage extends BasePage {

    // ─────────────────── LOCATORS ────────────────────────────────
    private static final String PAGE_TITLE        = ".title";
    private static final String CART_ITEMS        = ".cart_item";
    private static final String CART_ITEM_NAME    = ".inventory_item_name";
    private static final String CART_ITEM_PRICE   = ".inventory_item_price";
    private static final String CART_ITEM_QTY     = ".cart_quantity";
    private static final String REMOVE_BUTTON     = "button[id^='remove']";
    private static final String CHECKOUT_BUTTON   = "[data-test='checkout']";
    private static final String CONTINUE_SHOPPING = "[data-test='continue-shopping']";

    // ─────────────────── PAGE ACTIONS ────────────────────────────

    @Step("Verify cart page is loaded")
    public CartPage verifyPageLoaded() {
        waitForVisible(PAGE_TITLE);
        waitForUrl("cart");
        log.info("  Cart page loaded");
        return this;
    }

    @Step("Remove item '{itemName}' from cart")
    public CartPage removeItemByName(String itemName) {
        String removeBtn = String.format(
                "//div[contains(@class,'inventory_item_name') and text()='%s']" +
                "/ancestor::div[@class='cart_item']//button[contains(@id,'remove')]",
                itemName);
        click(removeBtn);
        log.info("   Removed '{}' from cart", itemName);
        return this;
    }

    @Step("Proceed to checkout")
    public void proceedToCheckout() {
        click(CHECKOUT_BUTTON);
        waitForUrl("checkout-step-one");
        log.info("  Proceeded to checkout");
    }

    @Step("Continue shopping")
    public void continueShopping() {
        click(CONTINUE_SHOPPING);
        waitForUrl("inventory");
    }

    // ─────────────────── VERIFICATION HELPERS ────────────────────

    public boolean isItemInCart(String itemName) {
        return isVisible(String.format(".inventory_item_name:has-text('%s')", itemName));
    }

    public int getCartItemCount() {
        return countElements(CART_ITEMS);
    }

    public List<String> getCartItemNames() {
        List<String> names = new ArrayList<>();
        Locator nameLocators = page.locator(CART_ITEM_NAME);
        for (int i = 0; i < nameLocators.count(); i++) {
            names.add(nameLocators.nth(i).textContent().trim());
        }
        return names;
    }

    public boolean isCartEmpty() {
        return getCartItemCount() == 0;
    }

    public String getPageTitle() {
        return getText(PAGE_TITLE);
    }

    public double getItemPrice(String itemName) {
        String priceSelector = String.format(
                "//div[contains(@class,'inventory_item_name') and text()='%s']" +
                "/ancestor::div[@class='cart_item']//div[contains(@class,'inventory_item_price')]",
                itemName);
        String priceText = getText(priceSelector).replace("$", "").trim();
        return Double.parseDouble(priceText);
    }
}
