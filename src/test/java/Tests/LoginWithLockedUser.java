package Tests;

import Base.BaseTest;
import Pages.LoginPage;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginWithLockedUser extends BaseTest {
    @BeforeMethod
    public void siteSetUp(){
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://www.saucedemo.com/");
        loginPage = new LoginPage();
    }
    @Test
    public void loginLockedUser() throws InterruptedException {

        loginPage.enterValidUsername("locked_out_user");
        loginPage.enterValidPassword("secret_sauce");
        loginPage.clickOnLoginButton();
        Thread.sleep(3000);
        Assert.assertTrue(loginPage.errorMessage.isDisplayed());
    }

    @AfterMethod
    public void cookies(){
        driver.manage().deleteAllCookies();
        driver.quit();
    }
}
