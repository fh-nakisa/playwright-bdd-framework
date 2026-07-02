package com.framework.pages;

import com.microsoft.playwright.Locator;
import io.qameta.allure.Step;

import java.util.ArrayList;
import java.util.List;

/**
 * InventoryPage — Page Object for the Products / Inventory screen.
 *
 * @author  Farhan Hameed
 * @version 1.0.0
 */
public class InventoryPage extends BasePage {

    // ─────────────────── LOCATORS ────────────────────────────────
    private static final String PAGE_TITLE          = ".title";
    private static final String INVENTORY_CONTAINER = ".inventory_list";
    private static final String INVENTORY_ITEMS     = ".inventory_item";
    private static final String ITEM_NAME           = ".inventory_item_name";
    private static final String ITEM_PRICE          = ".inventory_item_price";
    private static final String ITEM_DESCRIPTION    = ".inventory_item_desc";
    private static final String ADD_TO_CART_BTN     = "button[id^='add-to-cart']";
    private static final String REMOVE_BTN          = "button[id^='remove']";
    private static final String CART_BADGE          = ".shopping_cart_badge";
    private static final String CART_ICON           = ".shopping_cart_link";
    private static final String SORT_DROPDOWN       = "[data-test='product-sort-container']";
    private static final String BURGER_MENU_BTN     = "#react-burger-menu-btn";
    private static final String LOGOUT_LINK         = "#logout_sidebar_link";
    private static final String ALL_ITEMS_LINK      = "#inventory_sidebar_link";
    private static final String ABOUT_LINK          = "#about_sidebar_link";
    private static final String HEADER_LABEL        = ".app_logo";

    // ─────────────────── PAGE ACTIONS ────────────────────────────

    @Step("Verify inventory page is loaded")
    public InventoryPage verifyPageLoaded() {
        waitForVisible(INVENTORY_CONTAINER);
        waitForVisible(PAGE_TITLE);
        log.info("  Inventory page loaded");
        return this;
    }

    @Step("Add product '{productName}' to cart")
    public InventoryPage addProductToCartByName(String productName) {
        log.info("  Adding product to cart: {}", productName);
        String addBtnSelector = String.format(
                "//div[contains(@class,'inventory_item_name') and text()='%s']" +
                "/ancestor::div[@class='inventory_item']" +
                "//button[contains(@id,'add-to-cart')]",
                productName);
        click(addBtnSelector);
        return this;
    }

    @Step("Remove product '{productName}' from cart")
    public InventoryPage removeProductFromCartByName(String productName) {
        log.info("   Removing product from cart: {}", productName);
        String removeBtnSelector = String.format(
                "//div[contains(@class,'inventory_item_name') and text()='%s']" +
                "/ancestor::div[@class='inventory_item']" +
                "//button[contains(@id,'remove')]",
                productName);
        click(removeBtnSelector);
        return this;
    }

    @Step("Sort products by: {sortOption}")
    public InventoryPage sortProductsBy(String sortOption) {
        log.info("  Sorting products by: {}", sortOption);
        selectDropdownByLabel(SORT_DROPDOWN, sortOption);
        return this;
    }

    @Step("Click on product name: {productName}")
    public void clickOnProduct(String productName) {
        String productLocator = String.format(
                ".inventory_item_name:has-text('%s')", productName);
        click(productLocator);
        waitForPageLoad();
    }

    @Step("Navigate to shopping cart")
    public void goToCart() {
        click(CART_ICON);
        waitForUrl("cart");
        log.info("  Navigated to cart page");
    }

    @Step("Open burger menu")
    public InventoryPage openBurgerMenu() {
        click(BURGER_MENU_BTN);
        waitForVisible(LOGOUT_LINK);
        return this;
    }

    @Step("Logout via burger menu")
    public void logout() {
        openBurgerMenu();
        click(LOGOUT_LINK);
        waitForUrl("");
        log.info("  Logged out successfully");
    }

    // ─────────────────── VERIFICATION HELPERS ────────────────────

    public String getPageTitle() {
        return getText(PAGE_TITLE);
    }

    public int getCartBadgeCount() {
        if (!isVisible(CART_BADGE)) return 0;
        try {
            return Integer.parseInt(getText(CART_BADGE).trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public boolean isCartBadgeVisible() {
        return isVisible(CART_BADGE);
    }

    public int getTotalProductCount() {
        return countElements(INVENTORY_ITEMS);
    }

    public List<String> getAllProductNames() {
        List<String> names = new ArrayList<>();
        Locator items = page.locator(ITEM_NAME);
        for (int i = 0; i < items.count(); i++) {
            names.add(items.nth(i).textContent().trim());
        }
        return names;
    }

    public List<Double> getAllProductPrices() {
        List<Double> prices = new ArrayList<>();
        Locator priceLocators = page.locator(ITEM_PRICE);
        for (int i = 0; i < priceLocators.count(); i++) {
            String priceText = priceLocators.nth(i).textContent().trim().replace("$", "");
            prices.add(Double.parseDouble(priceText));
        }
        return prices;
    }

    public boolean isProductDisplayed(String productName) {
        return isVisible(String.format(".inventory_item_name:has-text('%s')", productName));
    }

    public boolean isInventoryPageDisplayed() {
        return isVisible(INVENTORY_CONTAINER);
    }

    public String getAppLogoText() {
        return getText(HEADER_LABEL);
    }
}
