package com.salesforce.tests;

import com.salesforce.base.BaseTest;
import com.salesforce.pages.LoginPage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class InvalidLoginTest extends BaseTest {

    private static final Logger logger = LoggerFactory.getLogger(InvalidLoginTest.class);

    private LoginPage loginPage;

    private static final String INVALID_USERNAME = "invalid.user@notexist.com";
    private static final String INVALID_PASSWORD = "WrongPassword@123";
    private static final String VALID_USERNAME = "your-valid-username@example.com";
    private static final String VALID_PASSWORD = "your-valid-password";
    private static final String EXPECTED_ERROR_MESSAGE = "Please check your username and password. If you still can't log in, contact your Salesforce administrator.";

    @BeforeMethod
    public void initPage() {
        logger.info("Initializing LoginPage object in InvalidLoginTest @BeforeMethod");
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateToLoginPage();
        } catch (Exception e) {
            logger.error("Failed to initialize LoginPage: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to initialize LoginPage: " + e.getMessage(), e);
        }
    }

    @DataProvider(name = "invalidCredentialsProvider")
    public Object[][] provideInvalidCredentials() {
        return new Object[][] {
                { INVALID_USERNAME, INVALID_PASSWORD, "Invalid username and invalid password" },
                { INVALID_USERNAME, VALID_PASSWORD, "Invalid username with valid password" },
                { VALID_USERNAME, INVALID_PASSWORD, "Valid username with invalid password" },
                { "", INVALID_PASSWORD, "Blank username with invalid password" },
                { INVALID_USERNAME, "", "Invalid username with blank password" },
                { "", "", "Both username and password blank" }
        };
    }

    @Test(priority = 1, dataProvider = "invalidCredentialsProvider", description = "Verify error message is displayed for all invalid credential combinations")
    public void verifyErrorMessageForInvalidCredentials(String username, String password, String scenarioDescription) {
        logger.info("Starting test: verifyErrorMessageForInvalidCredentials. Scenario: {}", scenarioDescription);
        try {
            loginPage.performLogin(username, password);

            Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                    "Error message should be displayed for scenario: " + scenarioDescription);

            String actualErrorMessage = loginPage.getErrorMessage();
            Assert.assertNotNull(actualErrorMessage,
                    "Error message text should not be null for scenario: " + scenarioDescription);
            Assert.assertFalse(actualErrorMessage.isEmpty(),
                    "Error message text should not be empty for scenario: " + scenarioDescription);

            logger.info("Test passed: verifyErrorMessageForInvalidCredentials. Scenario: {}", scenarioDescription);
        } catch (AssertionError e) {
            logger.error("Assertion logic failed in verifyErrorMessageForInvalidCredentials [{}]: {}",
                    scenarioDescription, e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.error("Unexpected error in verifyErrorMessageForInvalidCredentials [{}]: {}", scenarioDescription,
                    e.getMessage(), e);
            throw new RuntimeException(
                    "Error message verification failed for scenario [" + scenarioDescription + "]: " + e.getMessage(),
                    e);
        }
    }

    @Test(priority = 2, description = "Verify error message text content for invalid username and password")
    public void verifyErrorMessageTextForInvalidCredentials() {
        logger.info("Starting test: verifyErrorMessageTextForInvalidCredentials");
        try {
            loginPage.performLogin(INVALID_USERNAME, INVALID_PASSWORD);

            Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                    "Error message container should be displayed after invalid login");

            String actualErrorMessage = loginPage.getErrorMessage();
            Assert.assertEquals(actualErrorMessage, EXPECTED_ERROR_MESSAGE,
                    "Error message text does not match expected for invalid credentials");
            logger.info("Test passed: verifyErrorMessageTextForInvalidCredentials");
        } catch (AssertionError e) {
            logger.error("Assertion logic failed in verifyErrorMessageTextForInvalidCredentials: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.error("Unexpected error in verifyErrorMessageTextForInvalidCredentials: {}", e.getMessage(), e);
            throw new RuntimeException("Error message text verification failed: " + e.getMessage(), e);
        }
    }

    @Test(priority = 3, description = "Verify error message is displayed for blank username")
    public void verifyErrorMessageForBlankUsername() {
        logger.info("Starting test: verifyErrorMessageForBlankUsername");
        try {
            loginPage.performLogin("", VALID_PASSWORD);

            Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                    "Error message should be displayed when username is blank");

            String actualErrorMessage = loginPage.getErrorMessage();
            Assert.assertFalse(actualErrorMessage.isEmpty(),
                    "Error message should not be empty when username is blank");
            logger.info("Test passed: verifyErrorMessageForBlankUsername");
        } catch (AssertionError e) {
            logger.error("Assertion logic failed in verifyErrorMessageForBlankUsername: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.error("Unexpected error in verifyErrorMessageForBlankUsername: {}", e.getMessage(), e);
            throw new RuntimeException("Blank username error verification failed: " + e.getMessage(), e);
        }
    }

    @Test(priority = 4, description = "Verify error message is displayed for blank password")
    public void verifyErrorMessageForBlankPassword() {
        logger.info("Starting test: verifyErrorMessageForBlankPassword");
        try {
            loginPage.performLogin(VALID_USERNAME, "");

            Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                    "Error message should be displayed when password is blank");

            String actualErrorMessage = loginPage.getErrorMessage();
            Assert.assertFalse(actualErrorMessage.isEmpty(),
                    "Error message should not be empty when password is blank");
            logger.info("Test passed: verifyErrorMessageForBlankPassword");
        } catch (AssertionError e) {
            logger.error("Assertion logic failed in verifyErrorMessageForBlankPassword: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.error("Unexpected error in verifyErrorMessageForBlankPassword: {}", e.getMessage(), e);
            throw new RuntimeException("Blank password error verification failed: " + e.getMessage(), e);
        }
    }

    @Test(priority = 5, description = "Verify error message is displayed when both fields are blank")
    public void verifyErrorMessageForBothFieldsBlank() {
        logger.info("Starting test: verifyErrorMessageForBothFieldsBlank");
        try {
            loginPage.performLogin("", "");

            Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                    "Error message should be displayed when both fields are blank");

            String actualErrorMessage = loginPage.getErrorMessage();
            Assert.assertFalse(actualErrorMessage.isEmpty(),
                    "Error message should not be empty when both fields are blank");
            logger.info("Test passed: verifyErrorMessageForBothFieldsBlank");
        } catch (AssertionError e) {
            logger.error("Assertion logic failed in verifyErrorMessageForBothFieldsBlank: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.error("Unexpected error in verifyErrorMessageForBothFieldsBlank: {}", e.getMessage(), e);
            throw new RuntimeException("Both blank fields error verification failed: " + e.getMessage(), e);
        }
    }

    @Test(priority = 6, description = "Verify all UI elements remain visible after failed login attempt")
    public void verifyUIElementsVisibilityAfterFailedLogin() {
        logger.info("Starting test: verifyUIElementsVisibilityAfterFailedLogin");
        try {
            loginPage.performLogin(INVALID_USERNAME, INVALID_PASSWORD);

            Assert.assertTrue(loginPage.isUsernameFieldVisible(),
                    "Username field should remain visible after failed login");
            Assert.assertTrue(loginPage.isPasswordFieldVisible(),
                    "Password field should remain visible after failed login");
            Assert.assertTrue(loginPage.isLoginButtonVisible(),
                    "Login button should remain visible after failed login");
            Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                    "Error message should be visible after failed login");
            logger.info("Test passed: verifyUIElementsVisibilityAfterFailedLogin");
        } catch (AssertionError e) {
            logger.error("Assertion logic failed in verifyUIElementsVisibilityAfterFailedLogin: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.error("Unexpected error in verifyUIElementsVisibilityAfterFailedLogin: {}", e.getMessage(), e);
            throw new RuntimeException(
                    "UI element visibility after failed login verification failed: " + e.getMessage(), e);
        }
    }

    @Test(priority = 7, description = "Verify page URL remains on login page after failed login")
    public void verifyUrlRemainsOnLoginPageAfterFailedLogin() {
        logger.info("Starting test: verifyUrlRemainsOnLoginPageAfterFailedLogin");
        try {
            loginPage.performLogin(INVALID_USERNAME, INVALID_PASSWORD);

            String currentUrl = loginPage.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("login.salesforce.com"),
                    "URL should remain on login.salesforce.com after failed login but was: " + currentUrl);
            logger.info("Test passed: verifyUrlRemainsOnLoginPageAfterFailedLogin");
        } catch (AssertionError e) {
            logger.error("Assertion logic failed in verifyUrlRemainsOnLoginPageAfterFailedLogin: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.error("Unexpected error in verifyUrlRemainsOnLoginPageAfterFailedLogin: {}", e.getMessage(), e);
            throw new RuntimeException("URL verification after failed login failed: " + e.getMessage(), e);
        }
    }

    @Test(priority = 8, description = "Verify page title remains on login page after failed login")
    public void verifyTitleRemainsOnLoginPageAfterFailedLogin() {
        logger.info("Starting test: verifyTitleRemainsOnLoginPageAfterFailedLogin");
        try {
            loginPage.performLogin(INVALID_USERNAME, INVALID_PASSWORD);

            String actualTitle = loginPage.getPageTitle();
            Assert.assertTrue(actualTitle.contains("Salesforce"),
                    "Page title should still contain 'Salesforce' after failed login but was: " + actualTitle);
            logger.info("Test passed: verifyTitleRemainsOnLoginPageAfterFailedLogin");
        } catch (AssertionError e) {
            logger.error("Assertion logic failed in verifyTitleRemainsOnLoginPageAfterFailedLogin: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.error("Unexpected error in verifyTitleRemainsOnLoginPageAfterFailedLogin: {}", e.getMessage(), e);
            throw new RuntimeException("Title verification after failed login failed: " + e.getMessage(), e);
        }
    }
}