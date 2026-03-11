package com.salesforce.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class LoginPage {

    private static final Logger logger = LoggerFactory.getLogger(LoginPage.class);

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final int EXPLICIT_WAIT_SECONDS = 15;

    @FindBy(xpath = "//input[@id='username']")
    private WebElement usernameField;

    @FindBy(xpath = "//input[@id='password']")
    private WebElement passwordField;

    @FindBy(xpath = "//input[@id='Login']")
    private WebElement loginButton;

    @FindBy(xpath = "//input[@id='rememberUn']")
    private WebElement rememberMeCheckbox;

    @FindBy(xpath = "//div[@id='error']")
    private WebElement errorMessageContainer;

    @FindBy(xpath = "//div[@id='error']//p[@id='error-message-text']")
    private WebElement errorMessageText;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_WAIT_SECONDS));
        PageFactory.initElements(driver, this);
        logger.info("LoginPage initialized via PageFactory elements");
    }

    public void enterUsername(String username) {
        logger.info("Attempting to enter username: {}", username);
        try {
            wait.until(ExpectedConditions.visibilityOf(usernameField));
            usernameField.clear();
            usernameField.sendKeys(username);
            logger.info("Username entered successfully");
        } catch (Exception e) {
            logger.error("Failed to enter username: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to enter username: " + e.getMessage(), e);
        }
    }

    public void enterPassword(String password) {
        logger.info("Attempting to enter password");
        try {
            wait.until(ExpectedConditions.visibilityOf(passwordField));
            passwordField.clear();
            passwordField.sendKeys(password);
            logger.info("Password entered successfully");
        } catch (Exception e) {
            logger.error("Failed to enter password: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to enter password: " + e.getMessage(), e);
        }
    }

    public void clickLoginButton() {
        logger.info("Attempting to click Login button");
        try {
            wait.until(ExpectedConditions.elementToBeClickable(loginButton));
            loginButton.click();
            logger.info("Login button clicked successfully");
        } catch (Exception e) {
            logger.error("Failed to click login button: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to click login button: " + e.getMessage(), e);
        }
    }

    public void checkRememberMe() {
        logger.info("Attempting to check Remember Me checkbox");
        try {
            wait.until(ExpectedConditions.elementToBeClickable(rememberMeCheckbox));
            if (!rememberMeCheckbox.isSelected()) {
                rememberMeCheckbox.click();
                logger.info("Remember Me checkbox was checked");
            } else {
                logger.info("Remember Me checkbox was already checked");
            }
        } catch (Exception e) {
            logger.error("Failed to check Remember Me checkbox: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to check Remember Me checkbox: " + e.getMessage(), e);
        }
    }

    public void performLogin(String username, String password) {
        logger.info("Performing login action");
        try {
            enterUsername(username);
            enterPassword(password);
            clickLoginButton();
        } catch (Exception e) {
            logger.error("Login action failed: {}", e.getMessage(), e);
            throw new RuntimeException("Login action failed: " + e.getMessage(), e);
        }
    }

    public void performLoginWithRememberMe(String username, String password) {
        logger.info("Performing login with Remember Me action");
        try {
            enterUsername(username);
            enterPassword(password);
            checkRememberMe();
            clickLoginButton();
        } catch (Exception e) {
            logger.error("Login with Remember Me failed: {}", e.getMessage(), e);
            throw new RuntimeException("Login with Remember Me failed: " + e.getMessage(), e);
        }
    }

    public String getErrorMessage() {
        logger.info("Attempting to get error message from UI");
        try {
            wait.until(ExpectedConditions.visibilityOf(errorMessageText));
            String msg = errorMessageText.getText().trim();
            logger.info("Retrieved error message: {}", msg);
            return msg;
        } catch (Exception e) {
            logger.error("Failed to retrieve error message: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to retrieve error message: " + e.getMessage(), e);
        }
    }

    public boolean isErrorMessageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(errorMessageContainer));
            boolean displayed = errorMessageContainer.isDisplayed();
            logger.info("Error message is displayed: {}", displayed);
            return displayed;
        } catch (Exception e) {
            logger.warn("Error message container is not visible. Error: {}", e.getMessage());
            return false;
        }
    }

    public boolean isUsernameFieldVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOf(usernameField));
            return usernameField.isDisplayed();
        } catch (Exception e) {
            logger.warn("Username field is not visible.");
            return false;
        }
    }

    public boolean isPasswordFieldVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOf(passwordField));
            return passwordField.isDisplayed();
        } catch (Exception e) {
            logger.warn("Password field is not visible.");
            return false;
        }
    }

    public boolean isLoginButtonVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOf(loginButton));
            return loginButton.isDisplayed();
        } catch (Exception e) {
            logger.warn("Login button is not visible.");
            return false;
        }
    }

    public boolean isRememberMeCheckboxVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOf(rememberMeCheckbox));
            return rememberMeCheckbox.isDisplayed();
        } catch (Exception e) {
            logger.warn("Remember Me checkbox is not visible.");
            return false;
        }
    }

    public boolean isRememberMeChecked() {
        try {
            wait.until(ExpectedConditions.visibilityOf(rememberMeCheckbox));
            return rememberMeCheckbox.isSelected();
        } catch (Exception e) {
            logger.warn("Remember Me checkbox is not accessible.");
            return false;
        }
    }

    public String getPageTitle() {
        try {
            String title = driver.getTitle();
            logger.info("Current Page Title: {}", title);
            return title;
        } catch (Exception e) {
            logger.error("Failed to get page title: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to get page title: " + e.getMessage(), e);
        }
    }

    public String getCurrentUrl() {
        try {
            String url = driver.getCurrentUrl();
            logger.info("Current URL: {}", url);
            return url;
        } catch (Exception e) {
            logger.error("Failed to get current URL: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to get current URL: " + e.getMessage(), e);
        }
    }

    public void navigateToLoginPage() {
        logger.info("Navigating explicitly to Salesforce Login Page");
        try {
            driver.get("https://login.salesforce.com/?locale=in");
            wait.until(ExpectedConditions.visibilityOf(usernameField));
            logger.info("Successfully navigated to login page");
        } catch (Exception e) {
            logger.error("Failed to navigate to login page: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to navigate to login page: " + e.getMessage(), e);
        }
    }
}