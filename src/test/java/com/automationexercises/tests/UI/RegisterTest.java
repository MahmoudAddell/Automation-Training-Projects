package com.automationexercises.tests.UI;

import com.automationexercises.Utils.TimeManager;
import com.automationexercises.Utils.dataReader.JsonReader;
import com.automationexercises.apis.UserManagementAPI;
import com.automationexercises.drivers.GUIdriver;
import com.automationexercises.drivers.UITest;
import com.automationexercises.pages.SignUpPage;
import com.automationexercises.pages.SignupLoginPage;
import com.automationexercises.pages.components.NavigationBarComponent;
import com.automationexercises.tests.BaseTest;
import io.qameta.allure.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("Automation Exercises")
@Feature("UI User Management")
@Story("User Registration")
@Severity(SeverityLevel.CRITICAL)
@UITest


public class RegisterTest extends BaseTest {
    String Timestamp = TimeManager.getSimpleTimeStamp();

    @Description("run a testcase to verify that user can register with valid data, and validate the account created message, then delete the user using API")
    @Test
    public void ValidRegisterTC() {
        new SignupLoginPage(driver).navigate()
                .EnterSignupName(testdata.getJsonReader("name"))
                .EnterSignupEmail(testdata.getJsonReader("email") + Timestamp + "@example.com")
                .clickSignupButton();
                new SignUpPage(driver)
                .fillRegistrationForm(testdata.getJsonReader("titleMale"),
                        testdata.getJsonReader("password"),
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
                        testdata.getJsonReader("mobileNumber"))
                .clickCreateAccount()
                .validateAccountCreated();
        new UserManagementAPI()
                .deleteUser(testdata.getJsonReader("email") + Timestamp + "@example.com"
                        , testdata.getJsonReader("password"))
                .verifyAccountDeleted();

    }

    @Description("run a testcase to verify that user can't register with existing email, and validate the error message, then delete the user using API")
    @Test
    public void VerifyErrorMessageAccountCreated() {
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
 new SignupLoginPage(driver).navigate()
         .EnterSignupName(testdata.getJsonReader("name"))
         .EnterSignupEmail(testdata.getJsonReader("email") + Timestamp + "@example.com")
         .clickSignupButton()
         .validateSignupErrorMessage("Email Address already exist!");

        new UserManagementAPI()
                .deleteUser(testdata.getJsonReader("email") + Timestamp + "@example.com"
                        , testdata.getJsonReader("password"))
                .verifyAccountDeleted();


    }







    @BeforeClass
    public void PreTestRun() {

        testdata = new JsonReader("register-data");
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
