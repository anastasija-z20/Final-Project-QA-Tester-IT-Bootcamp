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

public class AddToCartFromDescription extends BaseTest {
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
    public void addFromProduct() throws InterruptedException {
        Assert.assertTrue(productsPage.cart.getText().isEmpty());
        Thread.sleep(2000);
        productsPage.clickOnProduct("Red");
        productsPage.addToCartButton.click();
        Thread.sleep(3000);
        Assert.assertTrue(productsPage.removeButton.isDisplayed());
        Assert.assertFalse(productsPage.cart.getText().isEmpty());

    }
    @AfterMethod
    public void cookies(){
        driver.manage().deleteAllCookies();
        driver.quit();
    }

}
