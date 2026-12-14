package Online;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class c1 {
    @Test
    void abc()
    {
        System.out.println("ABC");
    }
    @BeforeTest
    void bt()
    {
        System.out.println("bt");
    }

}
