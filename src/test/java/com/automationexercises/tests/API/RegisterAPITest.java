package com.automationexercises.tests.API;
import com.automationexercises.Utils.TimeManager;
import com.automationexercises.Utils.dataReader.JsonReader;
import com.automationexercises.apis.UserManagementAPI;
import com.automationexercises.tests.BaseTest;
import io.qameta.allure.*;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

@Epic("User Management")
@Feature("API Register")
@Story("Register User Using API")
@Severity(SeverityLevel.CRITICAL)
@Owner("Mahmoud Adel")

public class RegisterAPITest extends BaseTest {
    String Timestamp = TimeManager.getSimpleTimeStamp();


    @Description("run a testcase to verify that user register with email, and validate message, then delete the user using API")
    @Test
    public void VerifyMessageAccountCreated() {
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
                .verifyAccountCreated()
                .getUserDetails(testdata.getJsonReader("email") + Timestamp + "@example.com")
                .deleteUser(testdata.getJsonReader("email") + Timestamp + "@example.com"
                        , testdata.getJsonReader("password"))
                .verifyAccountDeleted();
    }


    @BeforeClass
    public void setup() {

        testdata = new JsonReader("register-data");
    }


}
