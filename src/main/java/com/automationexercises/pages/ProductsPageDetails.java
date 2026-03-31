package com.automationexercises.pages;

import com.automationexercises.Utils.dataReader.PropertyReader;
import com.automationexercises.Utils.logs.LogsManager;
import com.automationexercises.drivers.GUIdriver;
import com.automationexercises.pages.components.NavigationBarComponent;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class ProductsPageDetails {
    private final GUIdriver driver ;
    public NavigationBarComponent navigationBarComponent;

    public ProductsPageDetails(GUIdriver driver) {
        this.driver = driver;
        navigationBarComponent = new NavigationBarComponent(driver);

    }

    private final String productDetailsEndpoint = "/product_details/2";
    //locators
     private final By productName = By.cssSelector(".product-information > h2");
     private final By productPrice = By.cssSelector(".product-information > span > span");
     private final By reviewName = By.id("name") ;
     private final By reviewEmail = By.id("email") ;
     private final By reviewText = By.id("review") ;
     private final By submitReviewButton = By.id("button-review") ;
     private final By reviewSuccessMessage = By.cssSelector("#review-section span") ;

    //methods
    @Step("navigate to the product details page")
    public ProductsPageDetails navigate(){
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb") + productDetailsEndpoint);
        return this;
    }

    @Step("add a review for the product")
    public ProductsPageDetails addReview(String name , String email , String review ){
        driver.element().type(reviewName, name);
        driver.element().type(reviewEmail, email);
        driver.element().type(reviewText, review);
        driver.element().click(submitReviewButton);
        return this;
    }



    //validation
    @Step("validate that the product details are correct")
    public ProductsPageDetails validateProductDetails(String Pname , String Pprice){
     String actualname = driver.element().getText(productName);
     String actualPrice = driver.element().getText(productPrice);
     LogsManager.logInfo("product details : " + actualname + " , " + "Price" + actualPrice);
     driver.validation().Equals(actualname, Pname, "product name is not correct");
     driver.validation().Equals(actualPrice, Pprice, "product price is not correct");
     return this;
    }

    public ProductsPageDetails validateReviewSubmission(String expectedMessage){
        String actualMessage = driver.element().getText(reviewSuccessMessage);
        LogsManager.logInfo("Review submission message: " + actualMessage);
        driver.verification().Equals(actualMessage, expectedMessage, "Review submission message is not correct");
        return this;
    }
}
