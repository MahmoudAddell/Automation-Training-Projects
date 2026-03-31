package com.automationexercises.tests.UI;

import com.automationexercises.Utils.TimeManager;
import com.automationexercises.Utils.dataReader.JsonReader;
import com.automationexercises.apis.UserManagementAPI;
import com.automationexercises.drivers.GUIdriver;
import com.automationexercises.drivers.UITest;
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
@Story("User Login")
@Severity(SeverityLevel.CRITICAL)
@UITest

public class LoginTest extends BaseTest {

    String Timestamp = TimeManager.getSimpleTimeStamp();


@Description("run a testcase to verify that user can login with valid credentials, and validate the username label after login, then delete the user using API")
    @Test
    public void ValidLoginTC() {

        new UserManagementAPI().registerUser(
                        testdata.getJsonReader("name"),
                        testdata.getJsonReader("email") + Timestamp + "@example.com",
                        testdata.getJsonReader("password"),

                        testdata.getJsonReader("firstName"),
                        testdata.getJsonReader("lastName") )
                .verifyAccountCreated();
        new SignupLoginPage(driver).navigate()
                .EnterLoginEmail(testdata.getJsonReader("email") + Timestamp + "@example.com")
                .EnterLoginPassword(testdata.getJsonReader("password"))
                .clickLoginButton()
                .navigationBarComponent
                .validateUsernameLabel(testdata.getJsonReader("name"));

        new UserManagementAPI()
                .deleteUser(testdata.getJsonReader("email") + Timestamp + "@example.com"
                  , testdata.getJsonReader("password"))
                .verifyAccountDeleted();



    }

    @Description("run a testcase to verify that user can't login with invalid email, and validate the error message, then delete the user using API")
    @Test
    public void InvalidMailLoginTC() {

        new UserManagementAPI().registerUser(
                        testdata.getJsonReader("name"),
                        testdata.getJsonReader("email") + Timestamp + "@example.com",
                        testdata.getJsonReader("password"),

                        testdata.getJsonReader("firstName"),
                        testdata.getJsonReader("lastName") )
                .verifyAccountCreated();
        new SignupLoginPage(driver).navigate()
                .EnterLoginEmail(testdata.getJsonReader("email") +  "@example.com")
                .EnterLoginPassword(testdata.getJsonReader("password"))
                .clickLoginButton()
                .validateLoginErrorMessage("Your email or password is incorrect!");


        new UserManagementAPI()
                .deleteUser(testdata.getJsonReader("email") + Timestamp + "@example.com"
                        , testdata.getJsonReader("password"))
                .verifyAccountDeleted();



    }

    @Description("run a testcase to verify that user can't login with invalid password, and validate the error message, then delete the user using API")
    @Test
    public void InvalidPasswordLoginTC() {

        new UserManagementAPI().registerUser(
                        testdata.getJsonReader("name"),
                        testdata.getJsonReader("email") + Timestamp + "@example.com",
                        testdata.getJsonReader("password"),

                        testdata.getJsonReader("firstName"),
                        testdata.getJsonReader("lastName") )
                .verifyAccountCreated();
        new SignupLoginPage(driver).navigate()
                .EnterLoginEmail(testdata.getJsonReader("email") + Timestamp + "@example.com")
                .EnterLoginPassword(testdata.getJsonReader("password") + Timestamp)
                .clickLoginButton()
                .validateLoginErrorMessage("Your email or password is incorrect!");


        new UserManagementAPI()
                .deleteUser(testdata.getJsonReader("email") + Timestamp + "@example.com"
                        , testdata.getJsonReader("password"))
                .verifyAccountDeleted();



    }







    @BeforeClass
    public void PreTestRun() {

        testdata = new JsonReader("login-data");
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
