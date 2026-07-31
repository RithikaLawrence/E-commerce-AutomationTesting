package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    // Locators
    private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginButton = By.id("login-button");
    private By errorMessage = By.cssSelector("h3[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // Actions
    public void login(String username, String password) {
        enterText(driver.findElement(usernameField), username);
        enterText(driver.findElement(passwordField), password);
        clickElement(driver.findElement(loginButton));
    }

    public String getErrorMessage() {
        waitForElementToBeVisible(driver.findElement(errorMessage));
        return driver.findElement(errorMessage).getText();
    }
}
