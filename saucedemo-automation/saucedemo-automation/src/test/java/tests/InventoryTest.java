package tests;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;
import utils.ConfigReader;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InventoryTest extends BaseClass {

    private InventoryPage inventory;

    private static final String BACKPACK = "Sauce Labs Backpack";
    private static final String BIKE_LIGHT = "Sauce Labs Bike Light";

    // Runs after BaseClass.setup() (superclass @BeforeMethod runs first)
    @BeforeMethod(alwaysRun = true)
    public void loginFirst() {
        new LoginPage(driver).login(ConfigReader.get("username"), ConfigReader.get("password"));
        inventory = new InventoryPage(driver);
    }

    @Test(groups = {"smoke", "regression"})
    public void productCountTest() {
        Assert.assertEquals(inventory.getProductCount(), 6, "Expected 6 products");
    }

    @Test(groups = {"regression"})
    public void sortByNameAscendingTest() {
        inventory.sortBy("az");
        List<String> actual = inventory.getProductNames();
        List<String> expected = new ArrayList<>(actual);
        Collections.sort(expected);
        Assert.assertEquals(actual, expected, "Products should be sorted A to Z");
    }

    @Test(groups = {"regression"})
    public void sortByNameDescendingTest() {
        inventory.sortBy("za");
        List<String> actual = inventory.getProductNames();
        List<String> expected = new ArrayList<>(actual);
        expected.sort(Collections.reverseOrder());
        Assert.assertEquals(actual, expected, "Products should be sorted Z to A");
    }

    @Test(groups = {"regression"})
    public void sortByPriceLowToHighTest() {
        inventory.sortBy("lohi");
        List<Double> actual = inventory.getProductPrices();
        List<Double> expected = new ArrayList<>(actual);
        Collections.sort(expected);
        Assert.assertEquals(actual, expected, "Prices should be low to high");
    }

    @Test(groups = {"regression"})
    public void sortByPriceHighToLowTest() {
        inventory.sortBy("hilo");
        List<Double> actual = inventory.getProductPrices();
        List<Double> expected = new ArrayList<>(actual);
        expected.sort(Collections.reverseOrder());
        Assert.assertEquals(actual, expected, "Prices should be high to low");
    }

    @Test(groups = {"smoke", "regression"})
    public void addSingleItemToCartTest() {
        inventory.addToCart(BACKPACK);
        Assert.assertEquals(inventory.getCartCount(), 1);
        Assert.assertEquals(inventory.getButtonText(BACKPACK), "Remove");
    }

    @Test(groups = {"regression"})
    public void addMultipleItemsToCartTest() {
        inventory.addToCart(BACKPACK);
        inventory.addToCart(BIKE_LIGHT);
        Assert.assertEquals(inventory.getCartCount(), 2);
    }

    @Test(groups = {"regression"})
    public void removeItemFromInventoryTest() {
        inventory.addToCart(BACKPACK);
        inventory.removeFromCart(BACKPACK);
        Assert.assertEquals(inventory.getCartCount(), 0);
        Assert.assertEquals(inventory.getButtonText(BACKPACK), "Add to cart");
    }
}
