package Online;

import org.testng.annotations.*;

public class AnnoatationDemo {
//    @BeforeMethod
    @BeforeClass
    void login()
    {
        System.out.println("Login Successfull.....");
    }
    @Test(priority = 1)
    void search()
    {
        System.out.println("this is search");
    }
//    @AfterMethod
    @AfterClass
    void logout()
    {
        System.out.println("Advanced search...");
    }
    @Test(priority = 2)
    void advancedSearch()
    {
        System.out.println("this advanced Search");
    }
}
