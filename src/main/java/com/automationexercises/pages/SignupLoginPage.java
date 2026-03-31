package com.automationexercises.pages;

import com.automationexercises.Utils.dataReader.PropertyReader;
import com.automationexercises.drivers.GUIdriver;
import com.automationexercises.pages.components.NavigationBarComponent;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class SignupLoginPage {
   public NavigationBarComponent navigationBarComponent;
    private final GUIdriver driver;
    public SignupLoginPage(GUIdriver driver) {
        this.driver = driver;
       this.navigationBarComponent = new NavigationBarComponent(driver);

    }

    //locators
    private final String signuploginEndpoint = "/login";
private final By loginemailInput = By.cssSelector("[data-qa=\"login-email\"]");
private final By loginpasswordInput = By.cssSelector("[data-qa=\"login-password\"]");
private final By loginButton = By.cssSelector("[data-qa=\"login-button\"]");
private final By signupnameInput = By.cssSelector("[data-qa=\"signup-name\"]");
private final By signupemailInput = By.cssSelector("[data-qa=\"signup-email\"]");
private final By signupButton = By.cssSelector("[data-qa=\"signup-button\"]");
private final By loginErrorMessage = By.cssSelector(".login-form p");
private final By signupErrorMessage = By.cssSelector(".signup-form p");
private final By signupLabel = By.cssSelector(".signup-form h2");






    //actions
    @Step("navigate to the Signup/Login page")
public SignupLoginPage navigate() {
    driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb") + signuploginEndpoint);
    return this;
}



    @Step("Enter login email: {email}")
public SignupLoginPage EnterLoginEmail(String email) {
    driver.element().type(loginemailInput, email);
    return this;
}


    @Step("Enter login password: {password}")
public SignupLoginPage EnterLoginPassword(String password) {
    driver.element().type(loginpasswordInput, password);
    return this;
    }
    @Step("Click on the login button")
public SignupLoginPage clickLoginButton() {
    driver.element().click(loginButton);
    return this;
    }

    @Step("Enter signup name: {name}")
public SignupLoginPage EnterSignupName(String name) {
    driver.element().type(signupnameInput, name);
    return this;
    }

    @Step("Enter signup email: {email}")
public SignupLoginPage EnterSignupEmail(String email) {
    driver.element().type(signupemailInput, email);
    return this;
    }

    @Step("Click on the signup button")
public SignupLoginPage clickSignupButton() {
    driver.element().click(signupButton);
    return new SignupLoginPage(driver);
    }



    //validations
    @Step("Verify that the signup label is visible")
public SignupLoginPage validateSignupLabel() {
    driver.verification().iselementvisible(signupLabel);
    return this;
    }


    @Step("Verify login error message: {expectedMessage}")
public SignupLoginPage validateLoginErrorMessage(String expectedMessage) {
        String actualMessage = driver.element().getText(loginErrorMessage);
        driver.verification().Equals(actualMessage, expectedMessage, "Login error message validation");
        return this;
    }

    @Step("Verify signup error message: {expectedMessage}")
public SignupLoginPage validateSignupErrorMessage(String expectedMessage) {
        String actualMessage = driver.element().getText(signupErrorMessage);
        driver.verification().Equals(actualMessage, expectedMessage, "Signup error message validation");
        return this;
    }

}
