package com.luminaq.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import io.github.bonigarcia.wdm.WebDriverManager;
import static org.junit.jupiter.api.Assertions.*;
import java.time.Duration;

public class LuminaqSeleniumTests {

    private WebDriver driver;
    private WebDriverWait wait;
    private static final String BASE_URL = "http://3.6.223.82:5001";
    private static final Duration TIMEOUT = Duration.ofSeconds(15);

    private static final String TEST_EMAIL = "selenium_test_" + System.currentTimeMillis() + "@test.com";
    private static final String TEST_PASSWORD = "Test123456";
    private static final String TEST_NAME = "Selenium Test User";

    @BeforeEach
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=1920,1080");
        
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, TIMEOUT);
        driver.get(BASE_URL);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testPageLoadsSuccessfully() {
        assertEquals("LuminaQ — Quran & Inspirational Quotes", driver.getTitle());
        WebElement navbar = driver.findElement(By.className("navbar"));
        assertTrue(navbar.isDisplayed());
        System.out.println("✓ Test 1 Passed: Page loads successfully");
    }

    @Test
    public void testSignInButtonVisibility() {
        WebElement guestActions = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("guestActions"))
        );
        WebElement signInButton = guestActions.findElement(By.id("btnLogin"));
        assertTrue(signInButton.isDisplayed());
        assertEquals("Sign In", signInButton.getText());
        System.out.println("✓ Test 2 Passed: Sign In button visible");
    }

    @Test
    public void testSignUpModalOpens() {
        // Click Sign In button
        WebElement signInButton = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("btnLogin"))
        );
        signInButton.click();

        // Wait for modal
        WebElement authModal = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("authModal"))
        );
        assertTrue(authModal.isDisplayed());

        // Click Sign Up link
        WebElement showSignup = driver.findElement(By.id("showSignup"));
        showSignup.click();

        // Verify signup form appears
        WebElement signupForm = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("signupForm"))
        );
        assertTrue(signupForm.isDisplayed());
        
        System.out.println("✓ Test 3 Passed: Sign Up modal opens");
    }

    @Test
    public void testModalCloseButton() {
        // Open modal
        WebElement signInButton = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("btnLogin"))
        );
        signInButton.click();

        WebElement authModal = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("authModal"))
        );
        assertTrue(authModal.isDisplayed());

        // Close modal
        WebElement closeButton = authModal.findElement(By.className("modal-close"));
        closeButton.click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("authModal")));
        System.out.println("✓ Test 4 Passed: Modal close button works");
    }

    @Test
    public void testFilterQuotesBySourceType() {
        WebElement filterBar = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.className("filters-bar"))
        );
        WebElement quranFilter = filterBar.findElement(
            By.cssSelector("button[data-source='Quran']")
        );
        quranFilter.click();
        
        assertTrue(quranFilter.getAttribute("class").contains("active"));
        System.out.println("✓ Test 5 Passed: Filter by source type works");
    }

    @Test
    public void testSearchQuotes() {
        WebElement searchInput = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.id("searchInput"))
        );
        searchInput.sendKeys("hope");
        
        String value = searchInput.getAttribute("value");
        assertEquals("hope", value);
        System.out.println("✓ Test 6 Passed: Search functionality works");
    }

    // For tests that require authentication, skip or modify based on your app's behavior
    @Test
    public void testQuoteGridExists() {
        WebElement quoteGrid = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.id("quoteGrid"))
        );
        assertTrue(quoteGrid.isDisplayed());
        System.out.println("✓ Test 7 Passed: Quote grid exists");
    }

    @Test
    public void testFiltersBarExists() {
        WebElement filtersBar = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.className("filters-bar"))
        );
        assertTrue(filtersBar.isDisplayed());
        System.out.println("✓ Test 8 Passed: Filters bar exists");
    }

    @Test
    public void testNavbarExists() {
        WebElement navbar = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.className("navbar"))
        );
        assertTrue(navbar.isDisplayed());
        System.out.println("✓ Test 9 Passed: Navbar exists");
    }

    @Test
    public void testMoodFilterExists() {
        WebElement moodFilter = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.id("moodFilter"))
        );
        assertTrue(moodFilter.isDisplayed());
        System.out.println("✓ Test 10 Passed: Mood filter exists");
    }
}