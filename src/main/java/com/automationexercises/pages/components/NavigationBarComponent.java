package com.automationexercises.pages.components;

import com.automationexercises.Utils.dataReader.PropertyReader;
import com.automationexercises.Utils.logs.LogsManager;
import com.automationexercises.drivers.GUIdriver;
import com.automationexercises.pages.CartPage;
import com.automationexercises.pages.ContactUsPage;
import com.automationexercises.pages.ProductsPage;
import com.automationexercises.pages.SignupLoginPage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class NavigationBarComponent {
    private final GUIdriver driver;

    public NavigationBarComponent(GUIdriver driver) {
        this.driver = driver;
    }

    //locators
private final By homeLink = By.xpath("//a[.=' Home']");
private final By productsLink = By.cssSelector("a[href='/products']");
private final By cartLink = By.xpath("//a[.=' Cart']");
private final By signupLoginLink = By.cssSelector("a[href='/login']");
private final By testCasesLink = By.cssSelector("a[href='/test_cases']");
private final By apiTestingLink = By.cssSelector("a[href='/api_list']");
private final By contactUsLink = By.cssSelector("a[href='/contact_us']");
private final By HometextLabel = By.cssSelector("h1 > span");
private final By usernameLabel = By.tagName("b");








    //action
    @Step("Navigate to the base URL")
public NavigationBarComponent Navigate() {
    driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb"));
    return this;
}

@Step("Click on the Home link")
public NavigationBarComponent clickHome() {
    driver.element().click(homeLink);
    return this;
    }

@Step("Click on the Products link")
public ProductsPage clickProducts() {
    driver.element().click(productsLink);
    return new ProductsPage(driver);
    }
@Step("Click on the Cart link")
public CartPage clickCart() {
    driver.element().click(cartLink);
    return new CartPage(driver);
    }

    @Step("Click on the Signup/Login link")
    public SignupLoginPage clickSignupLogin() {
        driver.element().click(signupLoginLink);
        return new SignupLoginPage(driver);
    }

    @Step("Click on the ContactUs link")
    public ContactUsPage clickContactUs() {
        driver.element().click(contactUsLink);
        return new ContactUsPage(driver);
    }



    //validations

    @Step("Verify that the Home page label is visible")
    public NavigationBarComponent validateHomePage() {
        driver.verification().iselementvisible(HometextLabel);
        return this;
    }

    @Step("Verify that the username label is visible")
    public NavigationBarComponent validateUsernameLabel( String expectedUsername) {
       String actualUsername = driver.element().getText(usernameLabel);
        LogsManager.logInfo("Actual username: " + actualUsername);
        driver.verification().Equals(actualUsername, expectedUsername, "Username label text does not match)");

        return this;
    }
}
