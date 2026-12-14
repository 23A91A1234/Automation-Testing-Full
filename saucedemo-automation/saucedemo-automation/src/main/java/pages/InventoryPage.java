package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import utils.WaitUtils;

import java.util.List;
import java.util.stream.Collectors;

public class InventoryPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    // Locators
    private final By title = By.className("title");
    private final By items = By.className("inventory_item");
    private final By itemNames = By.className("inventory_item_name");
    private final By itemPrices = By.className("inventory_item_price");
    private final By sortDropdown = By.className("product_sort_container");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By cartLink = By.className("shopping_cart_link");
    private final By menuButton = By.id("react-burger-menu-btn");
    private final By logoutLink = By.id("logout_sidebar_link");
    private final By resetLink = By.id("reset_sidebar_link");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    // Dynamic locators: find the button inside the product card with the given name
    private By buttonFor(String productName) {
        return By.xpath("//div[contains(@class,'inventory_item_name') and normalize-space()='"
                + productName + "']/ancestor::div[@class='inventory_item']//button");
    }

    // Page info
    public String getTitle() {
        return wait.visible(title).getText();
    }

    public int getProductCount() {
        wait.visible(items);
        return driver.findElements(items).size();
    }

    public List<String> getProductNames() {
        wait.visible(itemNames);
        return driver.findElements(itemNames).stream()
                .map(WebElement::getText).collect(Collectors.toList());
    }

    public List<Double> getProductPrices() {
        wait.visible(itemPrices);
        return driver.findElements(itemPrices).stream()
                .map(e -> Double.parseDouble(e.getText().replace("$", "")))
                .collect(Collectors.toList());
    }

    // Sorting: "az", "za", "lohi", "hilo"
    public void sortBy(String value) {
        new Select(wait.visible(sortDropdown)).selectByValue(value);
    }

    // Cart actions
    public void addToCart(String productName) {
        wait.clickable(buttonFor(productName)).click();
    }

    public void removeFromCart(String productName) {
        wait.clickable(buttonFor(productName)).click();
    }

    public String getButtonText(String productName) {
        return wait.visible(buttonFor(productName)).getText();
    }

    public int getCartCount() {
        List<WebElement> badge = driver.findElements(cartBadge);
        return badge.isEmpty() ? 0 : Integer.parseInt(badge.get(0).getText());
    }

    public void openCart() {
        wait.clickable(cartLink).click();
    }

    // Menu actions
    public void openMenu() {
        wait.clickable(menuButton).click();
    }

    public void logout() {
        openMenu();
        wait.clickable(logoutLink).click();
    }

    public void resetAppState() {
        openMenu();
        wait.clickable(resetLink).click();
    }
}
