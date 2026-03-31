package com.automationexercises.tests.API;

import com.automationexercises.Utils.dataReader.JsonReader;
import com.automationexercises.apis.UserManagementAPI;
import com.automationexercises.tests.BaseTest;
import io.qameta.allure.*;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
@Epic("Products Management")
@Feature("API Products Management")
@Story("Search and List Products")
@Severity(SeverityLevel.CRITICAL)
@Owner("Mahmoud Adel")

public class ProductAPITest extends BaseTest {

    @Description("Get all Product details")
    @Test
    public void verifyProductsList() {
        new UserManagementAPI()
                .getProductsList();
    }

    @Description("Search product")
    @Test
    public void verifySearchProduct() {
        new UserManagementAPI()
                .searchProduct(testdata.getJsonReader("search_product")) ;
    }

    @BeforeClass
    public void setup() {

        testdata = new JsonReader("products-data");
    }
}
