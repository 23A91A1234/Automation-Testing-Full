package tests;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseClass {

    // ---------- Data providers ----------
    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return new Object[][] {
            {"standard_user", "secret_sauce"},
            {"problem_user", "secret_sauce"},
            {"performance_glitch_user", "secret_sauce"},
            {"visual_user", "secret_sauce"}
        };
    }

    @DataProvider(name = "invalidLoginData")
    public Object[][] getInvalidLoginData() {
        return new Object[][] {
            // username, password, expected error
            {"standard_user", "wrong_password",
                "Epic sadface: Username and password do not match any user in our records"},
            {"invalid_user", "secret_sauce",
                "Epic sadface: Username and password do not match any user in our records"},
            {"locked_out_user", "secret_sauce",
                "Epic sadface: Sorry, this user has been locked out."},
            {"", "secret_sauce", "Epic sadface: Username is required"},
            {"standard_user", "", "Epic sadface: Password is required"},
            {"", "", "Epic sadface: Username is required"}
        };
    }

    // ---------- Tests ----------
    @Test(dataProvider = "loginData", groups = {"smoke", "regression"})
    public void multipleLoginTest(String user, String pass) {
        LoginPage login = new LoginPage(driver);
        login.login(user, pass);
        Assert.assertEquals(login.getHomeTitle(), "Products");
    }

    @Test(dataProvider = "invalidLoginData", groups = {"regression"})
    public void invalidLoginTest(String user, String pass, String expectedError) {
        LoginPage login = new LoginPage(driver);
        login.login(user, pass);
        Assert.assertEquals(login.getErrorMessage(), expectedError);
    }

    @Test(groups = {"regression"})
    public void loginPageIsDisplayedTest() {
        LoginPage login = new LoginPage(driver);
        Assert.assertTrue(login.isLoginPageDisplayed(), "Login page should be displayed");
    }
}
