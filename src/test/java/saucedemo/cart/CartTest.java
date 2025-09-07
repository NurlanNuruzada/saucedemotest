package saucedemo.cart;

import org.junit.jupiter.api.Test;
import saucedemo.base.BaseTest;
import saucedemo.common.TestUtils;
import saucedemo.common.TestConstants;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CartTest extends BaseTest {

    @Test
    public void addRemoveCart() {
        // Login
        TestUtils.login(driver, wait, this);
        
        // Add products to cart
        TestUtils.addProductsToCart(driver, wait, this, TestConstants.BACKPACK, TestConstants.BIKE_LIGHT);

        // Go to cart
        TestUtils.goToCart(driver, wait, this);

        // Verify products are in cart
        assertTrue(TestUtils.isProductInCart(driver, TestConstants.BACKPACK));
        assertTrue(TestUtils.isProductInCart(driver, TestConstants.BIKE_LIGHT));

        // Remove one product
        TestUtils.removeProductFromCart(driver, wait, this, TestConstants.BIKE_LIGHT);

        // Verify removal
        assertTrue(TestUtils.isProductInCart(driver, TestConstants.BACKPACK));
        assertFalse(TestUtils.isProductInCart(driver, TestConstants.BIKE_LIGHT));
    }
}
