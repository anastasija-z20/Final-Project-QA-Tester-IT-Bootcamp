package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ProductsPage extends BaseTest {
    public ProductsPage(){
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "inventory_item_name")
    public List<WebElement> productName;
    @FindBy(className = "inventory_details_name")
    public WebElement nameOfProduct;
    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    public WebElement addBackpackToCart;
    @FindBy(id = "add-to-cart-sauce-labs-bike-light")
    public WebElement addLightToCart;
    @FindBy(id = "add-to-cart-test.allthethings()-t-shirt-(red)")
    public WebElement addRedShirtToCart;
    @FindBy(className = "shopping_cart_link")
    public WebElement cart;
    @FindBy(id = "react-burger-menu-btn")
    public  WebElement menuButton;
    @FindBy(id = "dynamic_catalog_sidebar_link")
    public WebElement catalogButton;
    @FindBy(id = "dynamic_catalog_lazy_load_link")
    public WebElement lazyLoadCatalog;
    @FindBy(id = "dynamic_catalog_spinner_link")
    public WebElement spinnerCatalog;
    @FindBy(id = "dynamic_catalog_slider_link")
    public WebElement sliderCatalog;
    @FindBy(className = "title")
    public WebElement catalog;
    @FindBy(id = "logout_sidebar_link")
    public WebElement logoutButton;
    @FindBy(id = "remove-test.allthethings()-t-shirt-(red)")
    public WebElement removeRedShirt;
    @FindBy(id = "remove-sauce-labs-backpack")
    public WebElement removeBackpack;
    @FindBy(id = "add-to-cart")
    public WebElement addToCartButton;
    @FindBy(id = "remove")
    public WebElement removeButton;
    @FindBy(className = "product_sort_container")
    public WebElement sortingProducts;

    public void clickOnProduct(String product){
        for(int i=0;i<productName.size();i++){
            if(productName.get(i).getText().contains(product)){
                js.executeScript("arguments[0].scrollIntoView({block: 'center'})", productName.get(i));
                productName.get(i).click();
                break;
            }
        }
    }
    public void addBackpack(){
        js.executeScript("arguments[0].scrollIntoView({block: 'center'})",addBackpackToCart);
        addBackpackToCart.click();
    }
    public void addLight(){
        js.executeScript("arguments[0].scrollIntoView({block: 'center'})", addLightToCart);
        addLightToCart.click();
    }
    public void addRedShirt(){
        js.executeScript("arguments[0].scrollIntoView({block: 'center'})", addRedShirtToCart);
        addRedShirtToCart.click();
    }
    public void clickOnMenuButton(){
        menuButton.click();
    }
}
