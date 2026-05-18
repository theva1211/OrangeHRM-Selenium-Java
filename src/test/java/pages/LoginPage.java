package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By usernameField        = By.name("username");
    private By passwordField        = By.name("password");
    private By loginButton          = By.cssSelector("button[type='submit']");
    private By errorMessage         = By.cssSelector(".oxd-alert-content-text");
    private By requiredFieldMessage = By.cssSelector(".oxd-input-field-error-message");
    private By dashboardHeader      = By.cssSelector(".oxd-topbar-header-breadcrumb");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void enterUsername(String username) {
        WebElement field = wait.until(
            ExpectedConditions.visibilityOfElementLocated(usernameField)
        );
        field.clear();
        field.sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    // Combined login action
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public boolean isDashboardVisible() {
        try {
            wait.until(
                ExpectedConditions.visibilityOfElementLocated(dashboardHeader)
            );
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorMessage() {
    try {
        // Wait a bit for the error to appear
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));

        // Try main alert banner first
        try {
            return shortWait.until(
                ExpectedConditions.visibilityOfElementLocated(errorMessage)
            ).getText();
        } catch (Exception e1) {
            // Try required field validation message
            try {
                return shortWait.until(
                    ExpectedConditions.visibilityOfElementLocated(requiredFieldMessage)
                ).getText();
            } catch (Exception e2) {
                return "";
            }
        }

        } catch (Exception e) {
            return "";
        }
    }
}