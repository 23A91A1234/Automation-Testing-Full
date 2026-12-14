package Online;

import org.testng.annotations.Test;

public class signUpTest {
    @Test(priority=1,groups ={"regression"})
    void signUpByEmail()
    {
        System.out.println("this is signup by email...");
    }
    @Test(priority=2,groups ={"regression"})
    void signUpByFacebook()
    {
        System.out.println("this is signup by facebook...");
    }
    @Test(priority=3,groups ={"regression"})
    void signUpByTwitter()
    {
        System.out.println("this is signup by twitter...");
    }
}
