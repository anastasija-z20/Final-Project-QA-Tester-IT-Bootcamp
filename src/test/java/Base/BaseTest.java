package Base;

import Pages.CheckoutPage;
import Pages.LoginPage;
import Pages.ProductsPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.time.Duration;

public class BaseTest {
    public static WebDriver driver;
    public LoginPage loginPage;
    public WebDriverWait wait;
    public JavascriptExecutor js = (JavascriptExecutor) driver;
    public ProductsPage productsPage;
    public CheckoutPage checkoutPage;
    @BeforeClass
    public void setup(){
        WebDriverManager.firefoxdriver().setup();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    @AfterClass
    public void quit(){
        driver.manage().deleteAllCookies();
        //driver.quit();
    }
}
