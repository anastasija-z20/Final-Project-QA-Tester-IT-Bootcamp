package Tests;

import Base.BaseTest;
import Pages.CheckoutPage;
import Pages.LoginPage;
import Pages.ProductsPage;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class GoToCheckoutAndBuy extends BaseTest {

    private static final Logger log = LoggerFactory.getLogger(GoToCheckoutAndBuy.class);

    @BeforeMethod
    public void pageSetUp(){
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://www.saucedemo.com/");
        loginPage = new LoginPage();
        productsPage = new ProductsPage();
        checkoutPage = new CheckoutPage();

        loginPage.enterValidUsername("standard_user");
        loginPage.enterValidPassword("secret_sauce");
        loginPage.clickOnLoginButton();
    }
    @Test
    public void checkout() throws InterruptedException {
        productsPage.addLight();
        productsPage.cart.click();
        Thread.sleep(3000);
        checkoutPage.checkoutButton.click();
        checkoutPage.enterFirstName("M");
        checkoutPage.enterLastName("Jo");
        checkoutPage.enterPostalCode("36");
        checkoutPage.continueButton.click();
        checkoutPage.finishButton.click();
        Assert.assertEquals(checkoutPage.ThankYou.getText(), "Thank you for your order!");
    }

    @AfterMethod
    public void cookies(){
        driver.manage().deleteAllCookies();
        driver.quit();
    }

}
