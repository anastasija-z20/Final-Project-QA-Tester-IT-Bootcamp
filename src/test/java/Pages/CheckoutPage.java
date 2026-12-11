package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage extends BaseTest {
    public CheckoutPage(){
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "checkout")
    public WebElement checkoutButton;
    @FindBy(id = "first-name")
    public WebElement firstNameField;
    @FindBy(id = "last-name")
    public WebElement lastNameField;
    @FindBy(id = "postal-code")
    public WebElement postalCode;
    @FindBy(id = "continue")
    public WebElement continueButton;
    @FindBy(id = "finish")
    public WebElement finishButton;
    @FindBy(className = "complete-header")
    public WebElement ThankYou;

    public void enterFirstName(String firstname){
        firstNameField.clear();
        firstNameField.sendKeys(firstname);
    }
    public void enterLastName(String lastname){
        lastNameField.clear();
        lastNameField.sendKeys(lastname);
    }
    public void enterPostalCode(String postalcode){
        postalCode.clear();
        postalCode.sendKeys(postalcode);
    }


}
