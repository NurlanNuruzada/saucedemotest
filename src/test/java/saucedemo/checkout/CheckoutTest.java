package saucedemo.checkout;

import org.junit.jupiter.api.Test;
import saucedemo.base.BaseTest;
import saucedemo.common.TestUtils;
import saucedemo.common.TestConstants;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class CheckoutTest extends BaseTest {

    private void loginAndAddTwo() {
        TestUtils.login(driver, wait, this);
        TestUtils.addProductsToCart(driver, wait, this, TestConstants.BACKPACK, TestConstants.BIKE_LIGHT);
    }

    @Test
    public void checkoutRequiresInfo() {
        loginAndAddTwo();

        // Go to cart and start checkout
        TestUtils.goToCart(driver, wait, this);
        TestUtils.startCheckout(driver, wait, this);

        // Submit empty form to trigger validation
        submitForm(By.cssSelector(TestConstants.CHECKOUT_FORM_SELECTOR));

        // Wait for error message
        TestUtils.waitForErrorMessage(wait);
        assertTrue(driver.getCurrentUrl().contains(TestConstants.CHECKOUT_STEP_ONE_URL_PART), 
                  "Should still be on step one when fields are empty");
    }

    @Test
    public void successfulCheckoutOverview() {
        loginAndAddTwo();

        // Go to cart and start checkout
        TestUtils.goToCart(driver, wait, this);
        TestUtils.startCheckout(driver, wait, this);

        // Fill and submit checkout form
        TestUtils.fillCheckoutForm(driver, wait, this);
        TestUtils.submitCheckoutForm(driver, wait, this);

        // Verify we're on step two
        assertTrue(driver.getCurrentUrl().contains(TestConstants.CHECKOUT_STEP_TWO_URL_PART));
    }
}
