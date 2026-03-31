package com.automationexercises.apis;

import com.automationexercises.Utils.logs.LogsManager;
import com.automationexercises.validations.Verification;
import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class UserManagementAPI {
    RequestSpecification requestSpecification;
    Response response;
    Verification verification ;

    public UserManagementAPI() {
        requestSpecification = RestAssured.given();
        verification = new Verification();
    }

    private static final String Register_endpoint = "/createAccount";
    private static final String DeleteAccount_endpoint = "/deleteAccount";
    private static final String AccountDetails_endpoint = "/getUserDetailByEmail";
    private static final String ProductsList_endpoint = "/productsList";
    private static final String BrandList_endpoint = "/brandsList";
    private static final String SearchProduct_endpoint = "/searchProduct" ;






    @Step("Create a user Account with full details")
    public UserManagementAPI registerUser(String name,String email,String password,String title ,String birth_date
            ,String birth_month,String birth_year,String firstname,String lastname
            ,String company,String address1,String address2,String country
            ,String zipcode,String state,String city,String mobile_number) {

        Map<String, String> formParams = new HashMap<>();
        formParams.put("name", name);
        formParams.put("email", email);
        formParams.put("password", password);
        formParams.put("title", title);
        formParams.put("birth_date", birth_date);
        formParams.put("birth_month", birth_month);
        formParams.put("birth_year", birth_year);
        formParams.put("firstname", firstname);
        formParams.put("lastname", lastname);
        formParams.put("company", company);
        formParams.put("address1", address1);
        formParams.put("address2", address2);
        formParams.put("country", country);
        formParams.put("zipcode", zipcode);
        formParams.put("state", state);
        formParams.put("city", city);
        formParams.put("mobile_number", mobile_number);
       response =  requestSpecification.spec(Builder.getUserManagementSpecification(formParams))
                .post(Register_endpoint);
        LogsManager.logInfo(response.asPrettyString());
        return this;
    }

    @Step("Create a user Account with Minimal details")
    public UserManagementAPI registerUser(String name,String email,String password,String firstname,String lastname
            ) {

        Map<String, String> formParams = new HashMap<>();
        formParams.put("name", name);
        formParams.put("email", email);
        formParams.put("password", password);
        formParams.put("title", "Mr");
        formParams.put("birth_date", "22");
        formParams.put("birth_month", "February");
        formParams.put("birth_year", "1998");
        formParams.put("firstname", firstname);
        formParams.put("lastname", lastname);
        formParams.put("company", "company");
        formParams.put("address1", "address1");
        formParams.put("address2", "address2");
        formParams.put("country", "Canada");
        formParams.put("zipcode", "12345");
        formParams.put("state", "state");
        formParams.put("city", "city");
        formParams.put("mobile_number", "123456798");
        response =  requestSpecification.spec(Builder.getUserManagementSpecification(formParams))
                .post(Register_endpoint);
        LogsManager.logInfo(response.asPrettyString());
        return this;
    }

    @Step("verify user account is created successfully")
    public UserManagementAPI verifyAccountCreated() {
        verification.Equals(response.jsonPath().get("message")   , "User created!"
                , "user is not created successfully");
        return this;
    }


    @Step("Get user account details")
    public UserManagementAPI getUserDetails(String email) {
        Map<String, String> formParams = new HashMap<>();
        formParams.put("email", email);
        response = requestSpecification.spec(Builder.getUserManagementSpecification(formParams))
                .get(AccountDetails_endpoint);
        LogsManager.logInfo(response.asPrettyString());
        return this;
    }

    @Step("Delete user account")
    public UserManagementAPI deleteUser(String email, String password) {
        Map<String, String> formParams = new HashMap<>();
        formParams.put("email", email);
        formParams.put("password", password);
        response = requestSpecification.spec(Builder.getUserManagementSpecification(formParams))
                .delete(DeleteAccount_endpoint);
        LogsManager.logInfo(response.asPrettyString());
        return this;
    }



    @Step("verify user account is deleted successfully")
    public UserManagementAPI verifyAccountDeleted() {
        verification.Equals(response.jsonPath().get("message")   , "Account deleted!"
                , "user is not deleted successfully");
        return this;
    }

    @Step("Get products list")
    public UserManagementAPI getProductsList() {
        response = requestSpecification.spec(Builder.getUserManagementSpecification(new HashMap<>()))
                .get(ProductsList_endpoint);
        LogsManager.logInfo(response.asPrettyString());
        return this;
    }
    @Step("Search product")
    public UserManagementAPI searchProduct(String search_product){
        Map<String, String> formParams = new HashMap<>();
        formParams.put("search_product", search_product);
        response = requestSpecification.spec(Builder.getUserManagementSpecification(formParams))
                .post(SearchProduct_endpoint);
        LogsManager.logInfo(response.asPrettyString());
        return this;
    }

    @Step("Get Brands list")
    public UserManagementAPI getBrandsList() {
        response = requestSpecification.spec(Builder.getUserManagementSpecification(new HashMap<>()))
                .get(BrandList_endpoint);
        LogsManager.logInfo(response.asPrettyString());
        return this;
    }


}
