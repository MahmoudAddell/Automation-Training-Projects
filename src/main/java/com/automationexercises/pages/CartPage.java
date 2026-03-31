package com.automationexercises.pages;

import com.automationexercises.Utils.dataReader.PropertyReader;
import com.automationexercises.Utils.logs.LogsManager;
import com.automationexercises.drivers.GUIdriver;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CartPage {
    private GUIdriver driver ;

    public CartPage(GUIdriver driver) {
        this.driver = driver;
    }

    //variables

   private String cartEndpoint = "/view_cart";

    //locators

    private final By proceedtocheckoutButton = By.xpath("//div //a[.='Proceed To Checkout']");

    // dynamicLocators

    private By productNameLocator(String productName){
        return By.xpath("//h4 /a[.='"+productName+"']");
    }
    private By productPriceLocator(String productName){
        return By.xpath("//h4 /a[.='"+productName+"'] //following::td[@class='cart_price']/p");
    }
    private By productQuantityLocator(String productName){
        return By.xpath("//h4 /a[.='"+productName+"'] //following::td[@class='cart_quantity']/button");
    }
    private By productTotalLocator(String productName){
        return By.xpath("//h4 /a[.='"+productName+"'] //following::td[@class='cart_total']/p");
    }
    private By removeProduct(String productName){
        return By.xpath("//h4 /a[.='"+productName+"'] //following::td[@class='cart_delete']/a");
    }

    //methods
    @Step("navigate to the product details page")
    public CartPage navigate(){
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb") + cartEndpoint);
        return this;
    }

    @Step("proceed to checkout")
   public CheckoutPage proceedToCheckout(){
        driver.element().click(proceedtocheckoutButton);
        return new CheckoutPage(driver) ;
    }
    @Step("remove product from cart")
    public CartPage RemoveProduct(String productName){
        driver.element().click(removeProduct(productName));
        return this ;
    }

    //validations
    @Step("verify product details")
    public CartPage verifyProductDetails(String productName , String productPrice , String productQuantity , String productTotal)
    {
        String actualName = driver.element().getText(productNameLocator(productName));
        String actualPrice = driver.element().getText(productPriceLocator(productName));
        String actualQuantity = driver.element().getText(productQuantityLocator(productName));
        String actualTotal = driver.element().getText(productTotalLocator(productName));

        LogsManager.logInfo("Cart Product Details: Name=" + actualName + ", Price=" + actualPrice + ", Qty=" + actualQuantity + ", Total=" + actualTotal);

        driver.validation().Equals(actualName, productName, "product name is not correct")
                .Equals(actualPrice,productPrice,"product price is not correct")
                .Equals(actualQuantity,productQuantity,"product quantity is not correct")
                .Equals(actualTotal,productTotal,"product total is not correct");
        return this;
    }


}
