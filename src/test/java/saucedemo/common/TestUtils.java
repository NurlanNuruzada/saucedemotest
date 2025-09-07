package saucedemo.common;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import saucedemo.base.BaseTest;

/**
 * Common test utilities to reduce code duplication
 */
public class TestUtils {
    
    /**
     * Performs standard login with default credentials
     */
    public static void login(WebDriver driver, WebDriverWait wait, BaseTest baseTest) {
        baseTest.type(By.id(TestConstants.USERNAME_SELECTOR), TestConstants.STANDARD_USER);
        baseTest.type(By.id(TestConstants.PASSWORD_SELECTOR), TestConstants.PASSWORD);
        baseTest.safeClick(By.id(TestConstants.LOGIN_BUTTON_SELECTOR));
        baseTest.waitForUrlContains(TestConstants.INVENTORY_URL_PART);
    }
    
    /**
     * Adds a product to cart by name
     */
    public static void addProductToCart(WebDriver driver, WebDriverWait wait, BaseTest baseTest, String productName) {
        By addButton = By.xpath(String.format(
            "//div[@class='inventory_item_name' and text()='%s']/ancestor::div[@class='inventory_item']//button[contains(@class,'btn_inventory')]",
            productName
        ));
        baseTest.safeClick(addButton);
    }
    
    /**
     * Adds multiple products to cart
     */
    public static void addProductsToCart(WebDriver driver, WebDriverWait wait, BaseTest baseTest, String... productNames) {
        for (String productName : productNames) {
            addProductToCart(driver, wait, baseTest, productName);
        }
    }
    
    /**
     * Navigates to cart page
     */
    public static void goToCart(WebDriver driver, WebDriverWait wait, BaseTest baseTest) {
        baseTest.safeClick(By.cssSelector(TestConstants.CART_LINK_SELECTOR));
        baseTest.waitForUrlContains(TestConstants.CART_URL_PART);
    }
    
    /**
     * Starts checkout process from cart
     */
    public static void startCheckout(WebDriver driver, WebDriverWait wait, BaseTest baseTest) {
        baseTest.safeClick(By.cssSelector(TestConstants.CHECKOUT_BUTTON_SELECTOR));
        baseTest.waitForUrlContains(TestConstants.CHECKOUT_STEP_ONE_URL_PART);
    }
    
    /**
     * Fills checkout form with test data
     */
    public static void fillCheckoutForm(WebDriver driver, WebDriverWait wait, BaseTest baseTest) {
        baseTest.type(By.id(TestConstants.FIRST_NAME_SELECTOR), TestConstants.FIRST_NAME);
        baseTest.type(By.id(TestConstants.LAST_NAME_SELECTOR), TestConstants.LAST_NAME);
        baseTest.type(By.id(TestConstants.POSTAL_CODE_SELECTOR), TestConstants.POSTAL_CODE);
    }
    
    /**
     * Submits checkout form and waits for step two
     */
    public static void submitCheckoutForm(WebDriver driver, WebDriverWait wait, BaseTest baseTest) {
        baseTest.submitForm(By.cssSelector(TestConstants.CHECKOUT_FORM_SELECTOR));
        baseTest.waitForUrlContains(TestConstants.CHECKOUT_STEP_TWO_URL_PART);
    }
    
    /**
     * Completes the order
     */
    public static void completeOrder(WebDriver driver, WebDriverWait wait, BaseTest baseTest) {
        baseTest.safeClick(By.cssSelector(TestConstants.FINISH_BUTTON_SELECTOR));
        baseTest.waitForUrlContains(TestConstants.CHECKOUT_COMPLETE_URL_PART);
    }
    
    /**
     * Removes product from cart by name
     */
    public static void removeProductFromCart(WebDriver driver, WebDriverWait wait, BaseTest baseTest, String productName) {
        By removeButton = By.xpath(String.format(
            "//div[contains(@class,'cart_item')][.//div[text()='%s']]//button[contains(.,'REMOVE')]",
            productName
        ));
        baseTest.safeClick(removeButton);
    }
    
    /**
     * Checks if product is in cart
     */
    public static boolean isProductInCart(WebDriver driver, String productName) {
        String cartText = driver.findElement(By.id(TestConstants.CART_CONTAINER_SELECTOR)).getText();
        return cartText.contains(productName);
    }
    
    /**
     * Waits for error message to appear
     */
    public static void waitForErrorMessage(WebDriverWait wait) {
        wait.until(ExpectedConditions.or(
            ExpectedConditions.visibilityOfElementLocated(By.cssSelector(TestConstants.ERROR_SELECTOR)),
            ExpectedConditions.visibilityOfElementLocated(By.cssSelector(TestConstants.ERROR_CONTAINER_SELECTOR))
        ));
    }
}
