package tests;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;
import utils.ConfigReader;

public class LogoutTest extends BaseClass {

    @Test(groups = {"smoke", "regression"})
    public void logoutTest() {
        LoginPage login = new LoginPage(driver);
        login.login(ConfigReader.get("username"), ConfigReader.get("password"));

        InventoryPage inventory = new InventoryPage(driver);
        inventory.logout();

        Assert.assertTrue(login.isLoginPageDisplayed(), "Should return to login page after logout");
    }

    @Test(groups = {"regression"})
    public void directAccessWithoutLoginTest() {
        driver.get(ConfigReader.get("url") + "inventory.html");

        LoginPage login = new LoginPage(driver);
        Assert.assertTrue(login.isLoginPageDisplayed(), "Login page should be shown");
        Assert.assertEquals(login.getErrorMessage(),
                "Epic sadface: You can only access '/inventory.html' when you are logged in.");
    }

    @Test(groups = {"regression"})
    public void resetAppStateTest() {
        LoginPage login = new LoginPage(driver);
        login.login(ConfigReader.get("username"), ConfigReader.get("password"));

        InventoryPage inventory = new InventoryPage(driver);
        inventory.addToCart("Sauce Labs Backpack");
        Assert.assertEquals(inventory.getCartCount(), 1);

        inventory.resetAppState();
        driver.navigate().refresh();
        Assert.assertEquals(inventory.getCartCount(), 0, "Cart should be reset");
    }
}
