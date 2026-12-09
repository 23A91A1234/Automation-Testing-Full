package Day1.Task6;


import org.testng.annotations.Test;

public class ex2{

    @Test
    public void openBrowser() {
        System.out.println("1. Open browser");
    }

    @Test
    public void login() {
        System.out.println("2. Login");
    }

    @Test
    public void searchCourse() {
        System.out.println("3. Search course");
    }

    @Test
    public void logout() {
        System.out.println("4. Logout");
    }
}