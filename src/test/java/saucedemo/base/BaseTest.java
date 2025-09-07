package saucedemo.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;

    protected final String baseUrl = "https://www.saucedemo.com/v1/";

    @BeforeEach
    public void setUp() {
        WebDriverManager.chromedriver().setup();
    
        ChromeOptions opts = new ChromeOptions();
        // run clean & quiet
        opts.addArguments("--incognito"); // disables saved creds/prompts
        opts.addArguments("--disable-notifications");
        opts.addArguments("--disable-infobars");
        // kill password manager & leak warning
        opts.addArguments("--disable-features=PasswordLeakDetection");
        // (older switches still help on some Chrome builds)
        java.util.Map<String, Object> prefs = new java.util.HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("autofill.profile_enabled", false);
        prefs.put("autofill.credit_card_enabled", false);
        opts.setExperimentalOption("prefs", prefs);
    
        // optional headless
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            opts.addArguments("--headless=new");
        }
    
        driver = new ChromeDriver(opts);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/v1/");
    }
    

    @AfterEach
    public void tearDown() {
        if (driver != null) driver.quit();
    }

    // ---------- helpers ----------
    public WebElement visible(By by) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }
    public WebElement clickable(By by) {
        return wait.until(ExpectedConditions.elementToBeClickable(by));
    }
    public void jsScroll(WebElement el) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center', inline:'center'});", el);
    }
    public void safeClick(By by) {
        WebElement el = clickable(by);
        jsScroll(el);
        try {
            el.click();
        } catch (Exception e1) {
            try {
                new Actions(driver).moveToElement(el).pause(Duration.ofMillis(80)).click().perform();
            } catch (Exception e2) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
            }
        }
    }
    public void type(By by, String text) {
        WebElement el = visible(by);
        jsScroll(el);
        el.clear();
        el.sendKeys(text);
    }
    public void submitForm(By formLocator) {
        WebElement form = visible(formLocator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].requestSubmit ? arguments[0].requestSubmit() : arguments[0].submit();", form);
    }
    public void waitForUrlContains(String part) {
        wait.until(ExpectedConditions.urlContains(part));
    }
}
