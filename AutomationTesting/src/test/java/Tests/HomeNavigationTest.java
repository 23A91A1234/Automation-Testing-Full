package Tests;

import Pages.HomeNavigations;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class HomeNavigationTest {
    WebDriver driver;
    JavascriptExecutor executor;
    HomeNavigationTest(WebDriver driver, JavascriptExecutor executor)
    {
        this.driver=driver;
        this.executor=executor;
    }
    public void go() throws InterruptedException{
        HomeNavigations hp = new HomeNavigations(driver, executor);
        hp.navigate();
    }
}
