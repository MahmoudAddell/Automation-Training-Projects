package com.automationexercises.pages;

import com.automationexercises.Utils.dataReader.PropertyReader;
import com.automationexercises.Utils.logs.LogsManager;
import com.automationexercises.drivers.GUIdriver;
import com.automationexercises.pages.components.NavigationBarComponent;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class ProductsPage {
    private final GUIdriver driver;
    public NavigationBarComponent navigationBarComponent;


    public ProductsPage(GUIdriver driver) {

        this.driver = driver;
         navigationBarComponent = new NavigationBarComponent(driver);

    }

    //variables
     private final String productpageEndpoint = "/products";

    //locators
    private final By searchProductField = By.id("search_product");
    private final By searchButton = By.id("submit_search");
    private final By addedLabel = By.cssSelector(".modal-body > p");
    private final By viewCartButton = By.cssSelector("p > [href=\"/view_cart\"]");
    private final By continueShopping = By.cssSelector(".modal-footer > button");


    //dynamicLocators



    private By ProductName(String productName){
        return By.xpath("//div[@class='overlay-content']//p[.='"+productName+"']");
    }

    private By ProductPrice(String productName){
        return By.xpath("//div[@class='overlay-content']//p[.='"+productName+"']/preceding-sibling::h2");
    }
    private By hoverOverProduct(String productName){
        return By.xpath("//div[@class='productinfo text-center']//p[.='"+productName+"']");
    }

    private By addProductToCartButton(String productName){
        return By.xpath("//div[@class='overlay-content']//p[.='"+productName+"']/following-sibling::a");
    }

    private By viewProduct(String productName){
        return By.xpath("//p[.='"+productName+"']//following::div[@class='choose']");
    }



    //methods
    @Step("navigate to the products page")
      public ProductsPage navigate() {
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb") + productpageEndpoint);
        return this;
}

@Step("search for a product: {productName}")
public ProductsPage searchForProduct(String productName) {
    driver.element().type(searchProductField, productName)
            .click(searchButton);
    return this;
}

@Step("add product: {productName} to cart")
public ProductsPage addProductToCart(String productName) {
        driver.element().hover(hoverOverProduct(productName))
                .click(addProductToCartButton(productName));
        return this;
}

@Step("get the price of product: {productName}")
public ProductsPageDetails ClickOnviewProduct(String productName) {
    driver.element().click(viewProduct(productName));
    return new ProductsPageDetails(driver);
}

@Step("click on view cart button for product: {productName}")
public CartPage ClickOnViewCart(){
        driver.element().click(viewCartButton);
        return new CartPage(driver);
}


@Step("click on continue shopping button for product: {productName}")
public ProductsPage ClickOnContinueShopping() {
    driver.element().click(continueShopping);
    return this;
}



    //validations
    @Step("validate product details for product: {productName} with price: {productPrice}")
    public ProductsPage validateProductDetails (String productName ,String productPrice){
        String actualProductName = driver.element().hover(ProductName(productName)).getText(ProductName(productName));
        String actualProductPrice = driver.element().hover(ProductName(productName)).getText(this.ProductPrice(productName));
        LogsManager.logInfo("Validating product details for product: " + productName , "with price: " + productPrice);
        driver.validation().Equals(actualProductName, productName , "Product name does not Match");
        driver.validation().Equals(actualProductPrice, productPrice , "Product price does not Match");
        return this;
    }

    @Step("validate added to cart message: {expectedMessage}")
    public ProductsPage validateAddedToCartMessage(String expectedMessage){
        String actualMessage = driver.element().getText(addedLabel);
        LogsManager.logInfo("Validating added to cart message: " + actualMessage);
        driver.verification().Equals(actualMessage, expectedMessage , "Added to cart message does not Match");
        return this;
    }

}
