package Online;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertion {
    @Test
    void test()
    {
        Assert.assertEquals("XYZ","XYZ");
        Assert.assertEquals(10,10);
        Assert.assertNotEquals(123,124);
        Assert.assertTrue(true);
    }
}
