package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class CheckoutInfoPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    private final By title = By.className("title");
    private final By firstName = By.id("first-name");
    private final By lastName = By.id("last-name");
    private final By postalCode = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By cancelButton = By.id("cancel");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    public CheckoutInfoPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    public String getTitle() {
        return wait.visible(title).getText();
    }

    public void fillInfo(String first, String last, String zip) {
        wait.visible(firstName).sendKeys(first);
        driver.findElement(lastName).sendKeys(last);
        driver.findElement(postalCode).sendKeys(zip);
    }

    public void clickContinue() {
        wait.clickable(continueButton).click();
    }

    public void clickCancel() {
        wait.clickable(cancelButton).click();
    }

    public void enterInfoAndContinue(String first, String last, String zip) {
        fillInfo(first, last, zip);
        clickContinue();
    }

    public String getErrorMessage() {
        return wait.visible(errorMessage).getText();
    }
}
