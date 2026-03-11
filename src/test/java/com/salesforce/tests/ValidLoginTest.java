package com.salesforce.tests;

import com.salesforce.base.BaseTest;
import com.salesforce.pages.LoginPage;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class ValidLoginTest extends BaseTest {

    private static final Logger logger = LoggerFactory.getLogger(ValidLoginTest.class);

    private LoginPage loginPage;

    private static final String VALID_USERNAME = "your-valid-username@example.com";
    private static final String VALID_PASSWORD = "your-valid-password";
    private static final String EXPECTED_POST_LOGIN_URL = "lightning.force.com";
    private static final String EXPECTED_LOGIN_PAGE_TITLE = "Salesforce";
    private static final int POST_LOGIN_WAIT_SECONDS = 20;

    @BeforeMethod
    public void initPage() {
        logger.info("Initializing LoginPage object in ValidLoginTest @BeforeMethod");
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateToLoginPage();
        } catch (Exception e) {
            logger.error("Failed to initialize LoginPage: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to initialize LoginPage: " + e.getMessage(), e);
        }
    }

    @Test(priority = 1, description = "Verify all UI elements are visible on login page")
    public void verifyLoginPageUIElementsPresence() {
        logger.info("Starting test: verifyLoginPageUIElementsPresence");
        try {
            Assert.assertTrue(loginPage.isUsernameFieldVisible(),
                    "Username field should be visible on login page");
            Assert.assertTrue(loginPage.isPasswordFieldVisible(),
                    "Password field should be visible on login page");
            Assert.assertTrue(loginPage.isLoginButtonVisible(),
                    "Login button should be visible on login page");
            Assert.assertTrue(loginPage.isRememberMeCheckboxVisible(),
                    "Remember Me checkbox should be visible on login page");
            logger.info("Test passed: verifyLoginPageUIElementsPresence");
        } catch (AssertionError e) {
            logger.error("Assertion logic failed in verifyLoginPageUIElementsPresence: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.error("Unexpected error in verifyLoginPageUIElementsPresence: {}", e.getMessage(), e);
            throw new RuntimeException("UI element presence verification failed: " + e.getMessage(), e);
        }
    }

    @Test(priority = 2, description = "Verify login page title before login")
    public void verifyLoginPageTitle() {
        logger.info("Starting test: verifyLoginPageTitle");
        try {
            String actualTitle = loginPage.getPageTitle();
            Assert.assertTrue(actualTitle.contains(EXPECTED_LOGIN_PAGE_TITLE),
                    "Page title should contain '" + EXPECTED_LOGIN_PAGE_TITLE + "' but was: " + actualTitle);
            logger.info("Test passed: verifyLoginPageTitle");
        } catch (AssertionError e) {
            logger.error("Assertion logic failed in verifyLoginPageTitle: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.error("Unexpected error in verifyLoginPageTitle: {}", e.getMessage(), e);
            throw new RuntimeException("Page title verification failed: " + e.getMessage(), e);
        }
    }

    @Test(priority = 3, description = "Verify login page URL before login")
    public void verifyLoginPageUrl() {
        logger.info("Starting test: verifyLoginPageUrl");
        try {
            String actualUrl = loginPage.getCurrentUrl();
            Assert.assertTrue(actualUrl.contains("login.salesforce.com"),
                    "URL should contain 'login.salesforce.com' but was: " + actualUrl);
            logger.info("Test passed: verifyLoginPageUrl");
        } catch (AssertionError e) {
            logger.error("Assertion logic failed in verifyLoginPageUrl: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.error("Unexpected error in verifyLoginPageUrl: {}", e.getMessage(), e);
            throw new RuntimeException("Login page URL verification failed: " + e.getMessage(), e);
        }
    }

    @Test(priority = 4, description = "Verify Remember Me checkbox selection")
    public void verifyRememberMeCheckboxSelection() {
        logger.info("Starting test: verifyRememberMeCheckboxSelection");
        try {
            loginPage.checkRememberMe();
            Assert.assertTrue(loginPage.isRememberMeChecked(),
                    "Remember Me checkbox should be checked after clicking");
            logger.info("Test passed: verifyRememberMeCheckboxSelection");
        } catch (AssertionError e) {
            logger.error("Assertion logic failed in verifyRememberMeCheckboxSelection: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.error("Unexpected error in verifyRememberMeCheckboxSelection: {}", e.getMessage(), e);
            throw new RuntimeException("Remember Me checkbox verification failed: " + e.getMessage(), e);
        }
    }

    @Test(priority = 5, description = "Verify successful login with valid credentials")
    public void verifySuccessfulLoginWithValidCredentials() {
        logger.info("Starting test: verifySuccessfulLoginWithValidCredentials");
        try {
            loginPage.performLogin(VALID_USERNAME, VALID_PASSWORD);

            WebDriverWait postLoginWait = new WebDriverWait(driver, Duration.ofSeconds(POST_LOGIN_WAIT_SECONDS));
            postLoginWait.until(ExpectedConditions.urlContains(EXPECTED_POST_LOGIN_URL));

            String postLoginUrl = loginPage.getCurrentUrl();
            Assert.assertTrue(postLoginUrl.contains(EXPECTED_POST_LOGIN_URL),
                    "Post-login URL should contain '" + EXPECTED_POST_LOGIN_URL + "' but was: " + postLoginUrl);
            logger.info("Test passed: verifySuccessfulLoginWithValidCredentials");
        } catch (AssertionError e) {
            logger.error("Assertion logic failed in verifySuccessfulLoginWithValidCredentials: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.error("Unexpected error in verifySuccessfulLoginWithValidCredentials: {}", e.getMessage(), e);
            throw new RuntimeException("Valid login verification failed: " + e.getMessage(), e);
        }
    }

    @Test(priority = 6, description = "Verify successful login with Remember Me checked")
    public void verifySuccessfulLoginWithRememberMe() {
        logger.info("Starting test: verifySuccessfulLoginWithRememberMe");
        try {
            loginPage.performLoginWithRememberMe(VALID_USERNAME, VALID_PASSWORD);

            WebDriverWait postLoginWait = new WebDriverWait(driver, Duration.ofSeconds(POST_LOGIN_WAIT_SECONDS));
            postLoginWait.until(ExpectedConditions.urlContains(EXPECTED_POST_LOGIN_URL));

            String postLoginUrl = loginPage.getCurrentUrl();
            Assert.assertTrue(postLoginUrl.contains(EXPECTED_POST_LOGIN_URL),
                    "Post-login URL with Remember Me should contain '" + EXPECTED_POST_LOGIN_URL + "' but was: "
                            + postLoginUrl);
            logger.info("Test passed: verifySuccessfulLoginWithRememberMe");
        } catch (AssertionError e) {
            logger.error("Assertion logic failed in verifySuccessfulLoginWithRememberMe: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.error("Unexpected error in verifySuccessfulLoginWithRememberMe: {}", e.getMessage(), e);
            throw new RuntimeException("Login with Remember Me verification failed: " + e.getMessage(), e);
        }
    }

    @Test(priority = 7, description = "Verify post-login page title after successful authentication")
    public void verifyPostLoginPageTitle() {
        logger.info("Starting test: verifyPostLoginPageTitle");
        try {
            loginPage.performLogin(VALID_USERNAME, VALID_PASSWORD);

            WebDriverWait postLoginWait = new WebDriverWait(driver, Duration.ofSeconds(POST_LOGIN_WAIT_SECONDS));
            postLoginWait.until(ExpectedConditions.urlContains(EXPECTED_POST_LOGIN_URL));

            String postLoginTitle = loginPage.getPageTitle();
            Assert.assertNotNull(postLoginTitle, "Post-login page title should not be null");
            Assert.assertFalse(postLoginTitle.isEmpty(), "Post-login page title should not be empty");
            logger.info("Test passed: verifyPostLoginPageTitle");
        } catch (AssertionError e) {
            logger.error("Assertion logic failed in verifyPostLoginPageTitle: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.error("Unexpected error in verifyPostLoginPageTitle: {}", e.getMessage(), e);
            throw new RuntimeException("Post-login title verification failed: " + e.getMessage(), e);
        }
    }
}