package saucedemo.e2e;

import org.junit.jupiter.api.Test;
import saucedemo.base.BaseTest;
import saucedemo.common.TestUtils;
import saucedemo.common.TestConstants;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class E2EOrderFlowTest extends BaseTest {

    @Test
    public void endToEndOrderFlow() {
        // Login
        TestUtils.login(driver, wait, this);

        // Add products to cart
        TestUtils.addProductsToCart(driver, wait, this, TestConstants.BACKPACK, TestConstants.BIKE_LIGHT);

        // Go to cart
        TestUtils.goToCart(driver, wait, this);

        // Start checkout
        TestUtils.startCheckout(driver, wait, this);

        // Fill checkout form
        TestUtils.fillCheckoutForm(driver, wait, this);

        // Submit checkout form
        TestUtils.submitCheckoutForm(driver, wait, this);

        // Complete order
        TestUtils.completeOrder(driver, wait, this);

        // Verify success message
        assertTrue(driver.getPageSource().toLowerCase().contains(TestConstants.THANK_YOU_MESSAGE));
    }
}
