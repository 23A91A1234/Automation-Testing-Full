package Online;

import org.testng.annotations.Test;

import java.sql.SQLOutput;

public class PaymentTests {
    @Test(priority = 1,groups = {"sanity","regression"})
    void paymentInRupees()
    {
        System.out.println("Payment in rupees...");
    }
    @Test(priority = 2,groups = {"sanity","regression"})
    void paymentInDollars()
    {
        System.out.println("Payment in dolllars...");
    }


}
