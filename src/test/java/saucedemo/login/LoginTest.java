package saucedemo.login;

import org.junit.jupiter.api.Test;
import saucedemo.base.BaseTest;
import saucedemo.common.TestUtils;
import saucedemo.common.TestConstants;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest extends BaseTest {
    @Test
    public void loginWorks() {
        TestUtils.login(driver, wait, this);
        assertTrue(driver.getCurrentUrl().contains(TestConstants.INVENTORY_URL_PART));
    }
}
