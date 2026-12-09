package Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPage {
    WebDriver driver;
    JavascriptExecutor executor;
   public LoginPage(WebDriver driver,JavascriptExecutor executor)
   {
       this.driver=driver;
       this.executor=executor;
   }
    By un=By.xpath("//*[@id=\"main-wrapper\"]/section/div/div/div/div/div/form/div[1]/input");
    By pass=By.xpath("//*[@id=\"main-wrapper\"]/section/div/div/div/div/div/form/div[2]/input");
    By sig=By.xpath("//*[@id=\"main-wrapper\"]/section/div/div/div/div/div/form/div[3]/button");
    public void Username(String name)
    {
        driver.findElement(un).sendKeys(name);
    }
    public void password(String passw)
    {
        driver.findElement(pass).sendKeys(passw);
    }
    public void login()
    {
        executor.executeScript("window.scrollBy(0,600)");
        driver.findElement(sig).click();
    }
}
