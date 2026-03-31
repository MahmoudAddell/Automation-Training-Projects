package com.automationexercises.tests.API;

import com.automationexercises.apis.UserManagementAPI;
import io.qameta.allure.*;
import org.testng.annotations.Test;
@Epic("Brands Management")
@Feature("API Brands")
@Story("Get All Brands List")
@Severity(SeverityLevel.CRITICAL)
@Owner("Mahmoud Adel")

public class BrandsAPITest {


    @Description("Get all Brands details")
    @Test
    public void verifyBrandsList() {
        new UserManagementAPI()
                .getBrandsList();
    }

}
