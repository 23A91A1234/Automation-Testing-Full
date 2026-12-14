package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

import java.util.List;
import java.util.stream.Collectors;

public class CheckoutOverviewPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    private final By title = By.className("title");
    private final By itemNames = By.className("inventory_item_name");
    private final By itemPrices = By.className("inventory_item_price");
    private final By subtotalLabel = By.className("summary_subtotal_label");
    private final By taxLabel = By.className("summary_tax_label");
    private final By totalLabel = By.className("summary_total_label");
    private final By finishButton = By.id("finish");

    public CheckoutOverviewPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    public String getTitle() {
        return wait.visible(title).getText();
    }

    public List<String> getItemNames() {
        return driver.findElements(itemNames).stream()
                .map(WebElement::getText).collect(Collectors.toList());
    }

    /** Sum of the individual item prices shown on the page. */
    public double getCalculatedItemTotal() {
        return driver.findElements(itemPrices).stream()
                .mapToDouble(e -> Double.parseDouble(e.getText().replace("$", "")))
                .sum();
    }

    public double getSubtotal() {
        return parseAmount(wait.visible(subtotalLabel).getText());
    }

    public double getTax() {
        return parseAmount(wait.visible(taxLabel).getText());
    }

    public double getTotal() {
        return parseAmount(wait.visible(totalLabel).getText());
    }

    public void clickFinish() {
        wait.clickable(finishButton).click();
    }

    // "Item total: $39.98" -> 39.98
    private double parseAmount(String text) {
        return Double.parseDouble(text.substring(text.indexOf('$') + 1).trim());
    }
}
