package Tests;

import Base.BaseTest;
import Pages.LoginPage;
import Pages.ProductsPage;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class ItemNotFound extends BaseTest {
    @BeforeMethod
    public void pageSetUp(){
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://www.saucedemo.com/");
        loginPage = new LoginPage();
        productsPage = new ProductsPage();

    }
    @Test
    public void itemNotFound() throws InterruptedException {
        loginPage.enterValidUsername("problem_user");
        loginPage.enterValidPassword("secret_sauce");
        loginPage.clickOnLoginButton();
        productsPage.clickOnProduct("Fleece Jacket");
        Thread.sleep(2000);
        Assert.assertTrue(productsPage.nameOfProduct.getText().contains("Fleece Jacket"));
    }

}
