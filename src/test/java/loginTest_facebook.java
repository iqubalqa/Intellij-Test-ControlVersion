import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.annotations.AfterTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class loginTest_facebook {

    WebDriver driver;
    @BeforeTest
    public void start(){
        driver = new ChromeDriver();
        driver.get("https://www.facebook.com/");
        driver.manage().window().maximize();
    }
    @Test

            public void login() {
        WebElement userName = driver.findElement(By.id("email"));
        userName.sendKeys("aiqubal2@gmail.com");

        WebElement pass = driver.findElement(By.id("pass"));
        pass.sendKeys("Professional@2AS");

        WebElement login_btn = driver.findElement(By.name("login"));
        login_btn.click();
    }
    @AfterTest
    public void quit() {
        driver.quit();
    }
}
