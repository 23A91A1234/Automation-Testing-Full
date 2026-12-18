package tests;

import base.BaseTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import utilites.ExcelUtils;

public class LoginTest extends BaseTest {

    private static final int MAX_LOGIN_CASES = 200;

    LoginPage lp;

    @BeforeMethod
    public void objectCreation() {
        lp = new LoginPage(driver);
    }

    @DataProvider(name = "loginData")
    public Object[][] getData() throws Exception {

        String filePath = System.getProperty("user.dir")
                + "/src/test/java/tests/resources/testdata/testdata 1.xlsx";

        return ExcelUtils.getExcelData(filePath, "Login", MAX_LOGIN_CASES);
    }

    @Test(dataProvider = "loginData")
    public void Login(String email, String password) {

        lp.ActualLoginPage();

        lp.loginFunction(email, password);
    }
}