package Online;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

public class c2 {
    @Test
    void xyz()
    {
        System.out.println("xyz");
    }
    @AfterClass
    void at()
    {
        System.out.println("this is AfterTest method");
    }
}
