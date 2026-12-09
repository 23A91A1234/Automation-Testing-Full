package Day1.Task5;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class NewTest2 {

    @Test(priority = 2)
    @Parameters({"roll", "password"})
    public void loginTest(String username, String password) {

        System.out.println("Username: " + username);
        System.out.println("Password: " + password);

    }
    @Test(priority = 1)
    @Parameters({"roll"})
    public void print(String roll)
    {
        System.out.println(roll);
    }
}
