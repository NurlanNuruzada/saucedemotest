package saucedemo.common;

/**
 * Centralized constants for test data and selectors
 */
public class TestConstants {
    
    // Test Users
    public static final String STANDARD_USER = "standard_user";
    public static final String PASSWORD = "secret_sauce";
    
    // Product Names
    public static final String BACKPACK = "Sauce Labs Backpack";
    public static final String BIKE_LIGHT = "Sauce Labs Bike Light";
    
    // Test User Data
    public static final String FIRST_NAME = "Nurlan";
    public static final String LAST_NAME = "Nur";
    public static final String POSTAL_CODE = "AZ1000";
    
    // Selectors
    public static final String USERNAME_SELECTOR = "user-name";
    public static final String PASSWORD_SELECTOR = "password";
    public static final String LOGIN_BUTTON_SELECTOR = "login-button";
    public static final String CART_LINK_SELECTOR = ".shopping_cart_link";
    public static final String CHECKOUT_BUTTON_SELECTOR = "a.btn_action.checkout_button";
    public static final String FINISH_BUTTON_SELECTOR = "a.btn_action.cart_button";
    public static final String FIRST_NAME_SELECTOR = "first-name";
    public static final String LAST_NAME_SELECTOR = "last-name";
    public static final String POSTAL_CODE_SELECTOR = "postal-code";
    public static final String CHECKOUT_FORM_SELECTOR = "#checkout_info_container form";
    public static final String CART_CONTAINER_SELECTOR = "cart_contents_container";
    
    // URLs
    public static final String INVENTORY_URL_PART = "inventory";
    public static final String CART_URL_PART = "cart";
    public static final String CHECKOUT_STEP_ONE_URL_PART = "checkout-step-one";
    public static final String CHECKOUT_STEP_TWO_URL_PART = "checkout-step-two";
    public static final String CHECKOUT_COMPLETE_URL_PART = "checkout-complete";
    
    // Error Selectors
    public static final String ERROR_SELECTOR = "h3[data-test='error']";
    public static final String ERROR_CONTAINER_SELECTOR = ".error-message-container";
    
    // Success Messages
    public static final String THANK_YOU_MESSAGE = "thank you for your order";
}
