package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class LoginPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    // Locators
    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By homeTitle = By.className("title");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    // Actions
    public void enterUsername(String user) {
        wait.visible(username).clear();
        driver.findElement(username).sendKeys(user);
    }

    public void enterPassword(String pass) {
        wait.visible(password).clear();
        driver.findElement(password).sendKeys(pass);
    }

    public void clickLogin() {
        wait.clickable(loginButton).click();
    }

    public void login(String user, String pass) {
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
    }

    // Getters / checks
    public String getHomeTitle() {
        return wait.visible(homeTitle).getText();
    }

    public String getErrorMessage() {
        return wait.visible(errorMessage).getText();
    }

    public boolean isLoginPageDisplayed() {
        return wait.isDisplayed(loginButton);
    }
}
