package Tests;
import Pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class LoginTest {
    WebDriver driver;
    JavascriptExecutor executor;
    public LoginTest(WebDriver driver,JavascriptExecutor executor)
    {
        this.driver=driver;
        this.executor=executor;
    }
    public void test() throws InterruptedException {
        driver.findElement(By.xpath("//*[@id=\"main-wrapper\"]/header/div[2]/div/div/div[3]/ul/li[1]/a")).click();
        LoginPage lp= new LoginPage(driver,executor);
        lp.Username("23A91A1234");
        lp.password("Bhavana#123");
        lp.login();
    }
}
