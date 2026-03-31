package com.automationexercises.tests.UI;

import com.automationexercises.Utils.dataReader.JsonReader;
import com.automationexercises.drivers.GUIdriver;
import com.automationexercises.drivers.UITest;
import com.automationexercises.pages.ProductsPage;
import com.automationexercises.pages.components.NavigationBarComponent;
import com.automationexercises.tests.BaseTest;
import io.qameta.allure.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("Automation Exercises")
@Feature("UI User Management")
@Story("User Adding review")
@Severity(SeverityLevel.CRITICAL)
@Owner("Mahmoud Adel")
@UITest
public class ProductsDetailsTest extends BaseTest {

@Description("verify product details")
@Test
public void verifyProductDetailsWithoutLoginTC(){
new ProductsPage(driver).navigate()
        .ClickOnviewProduct(testdata.getJsonReader("product.name"))
        .validateProductDetails(testdata.getJsonReader("product.name"),testdata.getJsonReader("product.price"));

}

@Description("verify product review")
@Test
public void verifyProductReviewWithoutLoginTC(){
    new ProductsPage(driver).navigate()
            .ClickOnviewProduct(testdata.getJsonReader("product.name"))
            .addReview(testdata.getJsonReader("review.name"),testdata.getJsonReader("review.email"),testdata.getJsonReader("review.review"))
            .validateReviewSubmission(testdata.getJsonReader("messages.review"));
}


    //configurations
    @BeforeClass
    public void PreTestRun() {

        testdata = new JsonReader("product-details-data");
    }

    @BeforeMethod
    public void setup() {
        driver = new GUIdriver();
        new NavigationBarComponent(driver).Navigate();
    }

    @AfterMethod
    public void tearDown() {
        driver.quitdriver();
    }
}
