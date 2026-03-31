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
@Feature("UI Cart Management")
@Story("User review Cart")
@Severity(SeverityLevel.CRITICAL)
@Owner("Mahmoud Adel")
@UITest
public class CartPageTest extends BaseTest {

    @Description("Verify that the correct product details are displayed in the cart after adding a product")
    @Test
    public void VerifyProductDetailsInCartTC() {
        new ProductsPage(driver).navigate()
                .addProductToCart(testdata.getJsonReader("product1.name"))
                .validateAddedToCartMessage(testdata.getJsonReader("messages.addToCartSuccess"))
                .ClickOnViewCart()
                .verifyProductDetails(
                        testdata.getJsonReader("product1.name"),
                        testdata.getJsonReader("product1.price"),
                        testdata.getJsonReader("product1.quantity"),
                        testdata.getJsonReader("product1.total")
                );
    }

    @BeforeClass
    public void PreTestRun() {
        testdata = new JsonReader("cart-data");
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
