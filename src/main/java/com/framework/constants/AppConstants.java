package com.framework.constants;

/**
 * AppConstants — Central repository for all test constants.
 *
 * @author  Farhan Hameed
 * @version 1.0.0
 */
public final class AppConstants {

    private AppConstants() {}

    // =================== URL PATHS ===================
    public static final String INVENTORY_URL       = "/inventory.html";
    public static final String CART_URL            = "/cart.html";
    public static final String CHECKOUT_STEP1_URL  = "/checkout-step-one.html";
    public static final String CHECKOUT_STEP2_URL  = "/checkout-step-two.html";
    public static final String CHECKOUT_DONE_URL   = "/checkout-complete.html";

    // =================== PAGE TITLES ===================
    public static final String PRODUCTS_TITLE      = "Products";
    public static final String CART_TITLE          = "Your Cart";
    public static final String CHECKOUT_INFO_TITLE = "Checkout: Your Information";
    public static final String CHECKOUT_OVERVIEW_TITLE = "Checkout: Overview";
    public static final String CHECKOUT_DONE_TITLE = "Checkout: Complete!";

    // =================== PRODUCTS ===================
    public static final String PRODUCT_BACKPACK           = "Sauce Labs Backpack";
    public static final String PRODUCT_BIKE_LIGHT         = "Sauce Labs Bike Light";
    public static final String PRODUCT_BOLT_T_SHIRT       = "Sauce Labs Bolt T-Shirt";
    public static final String PRODUCT_FLEECE_JACKET      = "Sauce Labs Fleece Jacket";
    public static final String PRODUCT_ONESIE             = "Sauce Labs Onesie";
    public static final String PRODUCT_T_SHIRT_RED        = "Test.allTheThings() T-Shirt (Red)";

    // =================== ERROR MESSAGES ===================
    public static final String ERR_USERNAME_REQUIRED      = "Epic sadface: Username is required";
    public static final String ERR_PASSWORD_REQUIRED      = "Epic sadface: Password is required";
    public static final String ERR_INVALID_CREDENTIALS    = "Epic sadface: Username and password do not match any user in this service";
    public static final String ERR_LOCKED_USER            = "Epic sadface: Sorry, this user has been locked out.";
    public static final String ERR_FIRST_NAME_REQUIRED    = "Error: First Name is required";
    public static final String ERR_LAST_NAME_REQUIRED     = "Error: Last Name is required";
    public static final String ERR_POSTAL_CODE_REQUIRED   = "Error: Postal Code is required";

    // =================== SUCCESS MESSAGES ===================
    public static final String ORDER_SUCCESS_HEADER = "Thank you for your order!";
    public static final String ORDER_SUCCESS_TEXT   = "Your order has been dispatched, and will arrive just as fast as the pony can get there!";

    // =================== SORT OPTIONS ===================
    public static final String SORT_NAME_AZ   = "Name (A to Z)";
    public static final String SORT_NAME_ZA   = "Name (Z to A)";
    public static final String SORT_PRICE_LOW = "Price (low to high)";
    public static final String SORT_PRICE_HIGH= "Price (high to low)";

    // =================== TIMEOUTS ===================
    public static final int DEFAULT_TIMEOUT    = 30_000;
    public static final int SHORT_TIMEOUT      = 5_000;
    public static final int LONG_TIMEOUT       = 60_000;
    public static final int PAGE_LOAD_TIMEOUT  = 30_000;

    // =================== RETRY ===================
    public static final int MAX_RETRY_COUNT    = 3;
    public static final int RETRY_INTERVAL_MS  = 1_000;
}
