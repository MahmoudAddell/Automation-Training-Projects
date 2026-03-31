package com.automationexercises.pages;

import com.automationexercises.drivers.GUIdriver;
import com.automationexercises.pages.components.NavigationBarComponent;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class SignUpPage {
private final GUIdriver driver;
    public SignUpPage(GUIdriver driver) {
        this.driver = driver;
    }



    //locators
private final By nameInput = By.cssSelector("[data-qa=\"name\"]");
private final By emailInput = By.cssSelector("[data-qa=\"email\"]");
private final By passwordInput = By.cssSelector("[data-qa=\"password\"]");
private final By dayDropdown = By.id("days");
private final By monthDropdown = By.id("months");
private final By yearDropdown = By.id("years");
private final By newsletterCheckbox = By.id("newsletter");
private final By offersCheckbox = By.id("optin");
private final By firstnameInput = By.id("first_name");
private final By lastnameInput = By.id("last_name");
private final By companyInput = By.id("company");
private final By address1Input = By.id("address1");
private final By address2Input = By.id("address2");
private final By countryDropdown = By.id("country");
private final By stateInput = By.id("state");
private final By cityInput = By.id("city");
private final By zipcodeInput = By.id("zipcode");
private final By mobileNumberInput = By.id("mobile_number");
private final By createAccountButton = By.cssSelector("[data-qa=\"create-account\"]");
private final By accountCreatedMessage = By.tagName("b");
private final By continueButton = By.cssSelector("[data-qa=\"continue-button\"]");
//private final By deleteAccountButton = By.cssSelector("[href=\"/delete_account\"]");


    //actions
    @Step("Choose title: {title}")
private SignUpPage chooseTitle(String title) {
    //code to select title (Mr./Mrs.)
    By titlelocator = By.xpath("//input[@value='"+title+"']");
    driver.element().click(titlelocator);
    return this;
}

@Step("Enter Registration Form")
public SignUpPage fillRegistrationForm(String title , String password, String day, String month, String year,
                                        String firstName, String lastName,
                                       String company, String address1, String address2, String country, String state,
                                       String city, String zipcode, String mobileNumber) {
    chooseTitle(title);

    driver.element().type(passwordInput, password);
    driver.element().SelectOptionFromDropdown(dayDropdown, day);
    driver.element().SelectOptionFromDropdown(monthDropdown, month);
    driver.element().SelectOptionFromDropdown(yearDropdown, year);
    driver.element().click(newsletterCheckbox);
    driver.element().click(offersCheckbox);
    driver.element().type(firstnameInput, firstName);
    driver.element().type(lastnameInput, lastName);
    driver.element().type(companyInput, company);
    driver.element().type(address1Input, address1);
    driver.element().type(address2Input, address2);
    driver.element().SelectOptionFromDropdown(countryDropdown, country);
    driver.element().type(stateInput, state);
    driver.element().type(cityInput, city);
    driver.element().type(zipcodeInput, zipcode);
    driver.element().type(mobileNumberInput, mobileNumber);
    return this;
}

@Step("Click on the Create Account button")
public SignUpPage clickCreateAccount() {
    driver.element().click(createAccountButton);
    return this;
}

@Step("Click on the Continue button")
public NavigationBarComponent clickContinue() {
    driver.element().click(continueButton);
    return new NavigationBarComponent(driver);
}

    //validations
@Step("Verify account created message is displayed")
public SignUpPage validateAccountCreated() {
    driver.verification().iselementvisible(accountCreatedMessage);
    return this;
}

//@Step("Click on the Delete Account button")
//public NavigationBarComponent clickDeleteAccount() {
//    driver.element().click(deleteAccountButton);
//    return new NavigationBarComponent(driver);
//}

}
