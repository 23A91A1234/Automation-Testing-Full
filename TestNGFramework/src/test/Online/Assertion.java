package Online;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Assertion {
    @Test
    void check()
    {
        String exp="Bhavana";
        String act="bhavana";
//        if(exp.equals(act))
//        {
//            System.out.println("test Passed");
//        }
//        else System.out.println("test failed");
        Assert.assertEquals(exp,act);
    }
}
