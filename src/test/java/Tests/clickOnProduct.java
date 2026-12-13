package Tests;

import Base.BaseTest;
import Pages.LoginPage;
import Pages.ProductsPage;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class clickOnProduct extends BaseTest {
    @BeforeMethod
    public void setUp(){
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://www.saucedemo.com/");
        loginPage = new LoginPage();
        productsPage = new ProductsPage();
        loginPage.enterValidUsername("standard_user");
        loginPage.enterValidPassword("secret_sauce");
        loginPage.clickOnLoginButton();
    }
    @Test
    public void clickOnProduct() throws InterruptedException {
        Thread.sleep(3000);
        productsPage.clickOnProduct("Onesie");
        Assert.assertTrue(productsPage.nameOfProduct.getText().contains("Onesie"));
    }

    @AfterMethod
    public void cookies(){
        driver.manage().deleteAllCookies();
        driver.quit();
    }
}
