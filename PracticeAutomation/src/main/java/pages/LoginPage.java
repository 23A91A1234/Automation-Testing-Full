package pages;
import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginPage  {
    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    By account = By.xpath("//span[normalize-space()='My Account']");
        By login = By.xpath("//a[normalize-space()='Login']");
        By email = By.xpath(" //input[@id='input-email']");
        By password = By.xpath(" //input[@id='input-password']");
        By loginBtn = By.xpath("//input[@value='Login']");

    public void ActualLoginPage()
    {
        driver.findElement(account).click();
        driver.findElement(login).click();
    }
    public void loginFunction(String em,String pass){
        driver.findElement(email).sendKeys(em);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginBtn).click();
    }
}
