package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

import java.util.List;
import java.util.stream.Collectors;

public class CartPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    private final By title = By.className("title");
    private final By cartItems = By.className("cart_item");
    private final By itemNames = By.className("inventory_item_name");
    private final By checkoutButton = By.id("checkout");
    private final By continueShopping = By.id("continue-shopping");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    private By removeButtonFor(String productName) {
        return By.xpath("//div[contains(@class,'inventory_item_name') and normalize-space()='"
                + productName + "']/ancestor::div[@class='cart_item']//button");
    }

    public String getTitle() {
        return wait.visible(title).getText();
    }

    public int getItemCount() {
        return driver.findElements(cartItems).size();
    }

    public List<String> getItemNames() {
        return driver.findElements(itemNames).stream()
                .map(WebElement::getText).collect(Collectors.toList());
    }

    public void removeItem(String productName) {
        wait.clickable(removeButtonFor(productName)).click();
    }

    public void clickContinueShopping() {
        wait.clickable(continueShopping).click();
    }

    public void clickCheckout() {
        wait.clickable(checkoutButton).click();
    }
}
