package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class CheckoutCompletePage {

    private final WaitUtils wait;

    private final By title = By.className("title");
    private final By completeHeader = By.className("complete-header");
    private final By backHome = By.id("back-to-products");

    public CheckoutCompletePage(WebDriver driver) {
        this.wait = new WaitUtils(driver);
    }

    public String getTitle() {
        return wait.visible(title).getText();
    }

    public String getConfirmationMessage() {
        return wait.visible(completeHeader).getText();
    }

    public void clickBackHome() {
        wait.clickable(backHome).click();
    }
}
