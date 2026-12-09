package Day1.Task7;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

@Ignore
public class ClassIgnore {

    @Test
    public void validLogin() {
        System.out.println("login");
    }


    @Test
    public void invalidLogin() {
        System.out.println("invalid");
    }   // ignored
}
