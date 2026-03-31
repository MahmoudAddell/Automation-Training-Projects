package com.automationexercises.tests.UI;

import com.automationexercises.Utils.TimeManager;
import com.automationexercises.Utils.dataReader.JsonReader;
import com.automationexercises.apis.UserManagementAPI;
import com.automationexercises.drivers.GUIdriver;
import com.automationexercises.drivers.UITest;
import com.automationexercises.pages.*;
import com.automationexercises.pages.components.NavigationBarComponent;
import com.automationexercises.tests.BaseTest;
import io.qameta.allure.*;
import org.testng.annotations.*;
@Epic("Checkout Management")
@Feature("UI Checkout Management")
@Story("User Checkout Management")
@Severity(SeverityLevel.CRITICAL)
@Owner("Mahmoud Adel")
@UITest
public class CheckoutTest extends BaseTest {
    String Timestamp = TimeManager.getSimpleTimeStamp();

    @Test
     public void registerNewAccTC()
    {
        new UserManagementAPI().registerUser(
                        testdata.getJsonReader("name"),
                        testdata.getJsonReader("email") + Timestamp + "@example.com",
                        testdata.getJsonReader("password"),
                        testdata.getJsonReader("titleMale"),
                        testdata.getJsonReader("day"),
                        testdata.getJsonReader("month"),
                        testdata.getJsonReader("year"),
                        testdata.getJsonReader("firstName"),
                        testdata.getJsonReader("lastName"),
                        testdata.getJsonReader("company"),
                        testdata.getJsonReader("address1"),
                        testdata.getJsonReader("address2"),
                        testdata.getJsonReader("country"),
                        testdata.getJsonReader("state"),
                        testdata.getJsonReader("city"),
                        testdata.getJsonReader("zipcode"),
                        testdata.getJsonReader("mobileNumber")
                )
                .verifyAccountCreated();
    }

    @Test(dependsOnMethods = {"registerNewAccTC"})
     public void loginTC()
    {
        new SignupLoginPage(driver).navigate()
                .EnterLoginEmail(testdata.getJsonReader("email") + Timestamp + "@example.com")
                .EnterLoginPassword(testdata.getJsonReader("password"))
                .clickLoginButton()
                .navigationBarComponent
                .validateUsernameLabel(testdata.getJsonReader("name"));

    }

    @Test(dependsOnMethods = {"loginTC" , "registerNewAccTC"})
    public void addProductToCartTC()
    {
        new ProductsPage(driver).navigate()
                .addProductToCart(testdata.getJsonReader("product.name"))
                .validateAddedToCartMessage(testdata.getJsonReader("messages.addToCartSuccess"))
                .ClickOnViewCart()
                .verifyProductDetails(
                        testdata.getJsonReader("product.name"),
                        testdata.getJsonReader("product.price"),
                        testdata.getJsonReader("product.quantity"),
                        testdata.getJsonReader("product.total")
                );

    }

    @Test(dependsOnMethods = {"addProductToCartTC" , "loginTC" , "registerNewAccTC"})
    public void checkoutTC()
    {
    new CartPage(driver)
            .proceedToCheckout()
            .verifyUserAddressDetails(
                    testdata.getJsonReader("address.name1"),
                    testdata.getJsonReader("titleMale"),
                    testdata.getJsonReader("firstName"),
                    testdata.getJsonReader("lastName"),
                    testdata.getJsonReader("company"),
                    testdata.getJsonReader("address1"),
                    testdata.getJsonReader("address2"),
                    testdata.getJsonReader("city"),
                    testdata.getJsonReader("state"),
                    testdata.getJsonReader("zipcode"),
                    testdata.getJsonReader("country"),
                    testdata.getJsonReader("mobileNumber")
            )
            .verifyUserAddressDetails(
                    testdata.getJsonReader("address.name2"),
                    testdata.getJsonReader("titleMale"),
                    testdata.getJsonReader("firstName"),
                    testdata.getJsonReader("lastName"),
                    testdata.getJsonReader("company"),
                    testdata.getJsonReader("address1"),
                    testdata.getJsonReader("address2"),
                    testdata.getJsonReader("city"),
                    testdata.getJsonReader("state"),
                    testdata.getJsonReader("zipcode"),
                    testdata.getJsonReader("country"),
                    testdata.getJsonReader("mobileNumber")
            );
    }

    @Test(dependsOnMethods = {"checkoutTC", "addProductToCartTC", "loginTC", "registerNewAccTC"})
    public void deleteAccountAfterVerifiedCheckoutTC(){
        new UserManagementAPI()
                .deleteUser(testdata.getJsonReader("email") + Timestamp + "@example.com" ,testdata.getJsonReader("password"))
                .verifyAccountDeleted();
    }

    @BeforeClass
    public void Setup() {

        testdata = new JsonReader("checkout-data");
        driver = new GUIdriver();
        new NavigationBarComponent(driver).Navigate();
    }



    @AfterClass
    public void tearDown() {
        driver.quitdriver();
    }
}
