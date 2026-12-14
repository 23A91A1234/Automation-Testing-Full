package tests;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.InventoryPage;
import pages.LoginPage;
import utils.ConfigReader;

import java.util.Arrays;

public class CartTest extends BaseClass {

    private InventoryPage inventory;
    private CartPage cart;

    private static final String BACKPACK = "Sauce Labs Backpack";
    private static final String BIKE_LIGHT = "Sauce Labs Bike Light";

    @BeforeMethod(alwaysRun = true)
    public void loginFirst() {
        new LoginPage(driver).login(ConfigReader.get("username"), ConfigReader.get("password"));
        inventory = new InventoryPage(driver);
        cart = new CartPage(driver);
    }

    @Test(groups = {"smoke", "regression"})
    public void addedItemsAppearInCartTest() {
        inventory.addToCart(BACKPACK);
        inventory.addToCart(BIKE_LIGHT);
        inventory.openCart();

        Assert.assertEquals(cart.getTitle(), "Your Cart");
        Assert.assertEquals(cart.getItemCount(), 2);
        Assert.assertTrue(cart.getItemNames().containsAll(Arrays.asList(BACKPACK, BIKE_LIGHT)));
    }

    @Test(groups = {"regression"})
    public void removeItemFromCartTest() {
        inventory.addToCart(BACKPACK);
        inventory.addToCart(BIKE_LIGHT);
        inventory.openCart();

        cart.removeItem(BACKPACK);

        Assert.assertEquals(cart.getItemCount(), 1);
        Assert.assertFalse(cart.getItemNames().contains(BACKPACK));
    }

    @Test(groups = {"regression"})
    public void emptyCartTest() {
        inventory.openCart();
        Assert.assertEquals(cart.getItemCount(), 0, "Cart should be empty");
    }

    @Test(groups = {"regression"})
    public void continueShoppingTest() {
        inventory.openCart();
        cart.clickContinueShopping();
        Assert.assertEquals(inventory.getTitle(), "Products");
    }
}
