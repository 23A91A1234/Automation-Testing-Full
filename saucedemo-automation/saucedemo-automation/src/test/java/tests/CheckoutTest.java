package tests;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutCompletePage;
import pages.CheckoutInfoPage;
import pages.CheckoutOverviewPage;
import pages.InventoryPage;
import pages.LoginPage;
import utils.ConfigReader;

public class CheckoutTest extends BaseClass {

    private InventoryPage inventory;
    private CartPage cart;
    private CheckoutInfoPage info;
    private CheckoutOverviewPage overview;
    private CheckoutCompletePage complete;

    private static final String BACKPACK = "Sauce Labs Backpack";   // 29.99
    private static final String BIKE_LIGHT = "Sauce Labs Bike Light"; // 9.99

    @BeforeMethod(alwaysRun = true)
    public void loginFirst() {
        new LoginPage(driver).login(ConfigReader.get("username"), ConfigReader.get("password"));
        inventory = new InventoryPage(driver);
        cart = new CartPage(driver);
        info = new CheckoutInfoPage(driver);
        overview = new CheckoutOverviewPage(driver);
        complete = new CheckoutCompletePage(driver);
    }

    @DataProvider(name = "missingInfoData")
    public Object[][] missingInfoData() {
        return new Object[][] {
            // first, last, zip, expected error
            {"", "Doe", "12345", "Error: First Name is required"},
            {"John", "", "12345", "Error: Last Name is required"},
            {"John", "Doe", "", "Error: Postal Code is required"}
        };
    }

    private void goToCheckoutInfo() {
        inventory.addToCart(BACKPACK);
        inventory.addToCart(BIKE_LIGHT);
        inventory.openCart();
        cart.clickCheckout();
    }

    @Test(groups = {"smoke", "regression"})
    public void completeCheckoutEndToEndTest() {
        goToCheckoutInfo();
        Assert.assertEquals(info.getTitle(), "Checkout: Your Information");

        info.enterInfoAndContinue("John", "Doe", "560001");
        Assert.assertEquals(overview.getTitle(), "Checkout: Overview");

        overview.clickFinish();
        Assert.assertEquals(complete.getTitle(), "Checkout: Complete!");
        Assert.assertEquals(complete.getConfirmationMessage(), "Thank you for your order!");

        complete.clickBackHome();
        Assert.assertEquals(inventory.getTitle(), "Products");
        Assert.assertEquals(inventory.getCartCount(), 0, "Cart should be empty after order");
    }

    @Test(dataProvider = "missingInfoData", groups = {"regression"})
    public void missingCheckoutInfoTest(String first, String last, String zip, String expectedError) {
        goToCheckoutInfo();
        info.enterInfoAndContinue(first, last, zip);
        Assert.assertEquals(info.getErrorMessage(), expectedError);
    }

    @Test(groups = {"regression"})
    public void orderSummaryItemsTest() {
        goToCheckoutInfo();
        info.enterInfoAndContinue("John", "Doe", "560001");

        Assert.assertEquals(overview.getItemNames().size(), 2);
        Assert.assertTrue(overview.getItemNames().contains(BACKPACK));
        Assert.assertTrue(overview.getItemNames().contains(BIKE_LIGHT));
    }

    @Test(groups = {"regression"})
    public void totalPriceCalculationTest() {
        goToCheckoutInfo();
        info.enterInfoAndContinue("John", "Doe", "560001");

        double itemsSum = overview.getCalculatedItemTotal();
        Assert.assertEquals(overview.getSubtotal(), itemsSum, 0.01, "Subtotal mismatch");
        Assert.assertEquals(overview.getTotal(),
                overview.getSubtotal() + overview.getTax(), 0.01, "Total = subtotal + tax");
    }

    @Test(groups = {"regression"})
    public void cancelCheckoutTest() {
        goToCheckoutInfo();
        info.clickCancel();
        Assert.assertEquals(cart.getTitle(), "Your Cart");
    }
}
