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

public class CatalogPicker extends BaseTest {

    @BeforeMethod
    public void pageSetUp(){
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
    public void catalog() throws InterruptedException {
        Thread.sleep(2000);
        productsPage.clickOnMenuButton();
        productsPage.catalogButton.click();
        Thread.sleep(3000);
        productsPage.lazyLoadCatalog.click();
        productsPage.clickOnMenuButton();
        productsPage.catalogButton.click();
        productsPage.spinnerCatalog.click();
        productsPage.clickOnMenuButton();
        productsPage.catalogButton.click();
        productsPage.sliderCatalog.click();
        Assert.assertTrue(productsPage.catalog.getText().contains("Catalog"));
    }

    @AfterMethod
    public void cookies(){
        driver.manage().deleteAllCookies();
        driver.quit();
    }
}
