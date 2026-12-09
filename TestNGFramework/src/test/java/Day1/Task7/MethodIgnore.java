package Day1.Task7;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

public class MethodIgnore {
    @Test
    public void validLogin() {
        System.out.println("login");
    }

    @Ignore
    @Test(enabled=true)
    public void invalidLogin() {
        System.out.println("invalid");
    }   // ignored
}
