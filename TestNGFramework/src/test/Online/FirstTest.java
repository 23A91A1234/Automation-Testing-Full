package Online;

import org.testng.annotations.Test;

/*
1) open the applicatin
2)login to application
3) logout from application
 */
public class FirstTest {
    @Test(priority = -1)
    void openApp()
    {
        System.out.println("Opening Application");
    }
    @Test(priority = 3)
    void Login()
    {
        System.out.println("Login to Application");
    }
    @Test(priority = 3)
    void Logout()
    {
        System.out.println("Logout from Application");
    }
}
