package com.automationexercises.tests.UI;

import com.automationexercises.Utils.TimeManager;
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
@Story("User searching & adding Products")
@Severity(SeverityLevel.CRITICAL)
@Owner("Mahmoud Adel")
@UITest
public class ProductsTest extends BaseTest {




    @Description("run a testcase to verify that user can search for a product, and validate the product details")
    @Test
    public void SearchProductWithoutLoginTC() {
        new ProductsPage(driver).navigate()
                .searchForProduct(testdata.getJsonReader("searchedproduct.name"))
                .validateProductDetails(
                        testdata.getJsonReader("searchedproduct.name"),
                        testdata.getJsonReader("searchedproduct.price"));
    }


    @Test
    public void AddProductToCartWithoutLoginTC() {
        new ProductsPage(driver).navigate()
                .addProductToCart(testdata.getJsonReader("product1.name"))
                .validateAddedToCartMessage(testdata.getJsonReader("messages.addToCartSuccess"));
    }




    //configurations
    @BeforeClass
    public void PreTestRun() {

        testdata = new JsonReader("products-data");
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
