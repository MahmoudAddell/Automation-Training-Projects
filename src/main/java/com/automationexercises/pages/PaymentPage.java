package com.automationexercises.pages;

import com.automationexercises.drivers.GUIdriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class PaymentPage {
    private GUIdriver driver ;
    public PaymentPage(GUIdriver driver) {
        this.driver = driver;
    }


    //variables
     private String paymentEndPoint = "/payment" ;


    //locators
     private final By nameOncard = By.name("name_on_card");
     private final By cardNumber = By.name("card_number");
    private final By cvc = By.name("cvc");
    private final By ExpirationMonth = By.name("expiry_month");
     private final By ExpirationYear = By.name("expiry_year");
     private final By ConfirmButton = By.id("submit") ;
    private final By successMessage = By.xpath("//b[.='Order Placed!']");
 private final By downloadinvoiceButton = By.cssSelector("[href=\"/download_invoice/400\"]");

    //methods
    @Step("Fill payment details and confirm order")
    public PaymentPage payAndConfirm(String name, String cardNum, String cvcCode, String month, String year) {
        driver.element().type(nameOncard, name)
                .type(cardNumber, cardNum)
                .type(cvc, cvcCode)
                .type(ExpirationMonth, month)
                .type(ExpirationYear, year)
                .click(ConfirmButton);
        return this;
    }



    //validations
    @Step("Verify success message")
    public PaymentPage verifySuccessMessage(String expectedMessage) {
        driver.verification().Equals(driver.element().getText(successMessage), expectedMessage, "Success message is not correct");
        return this;
    }

    @Step("Download invoice")
    public PaymentPage downloadInvoice() {
        driver.element().click(downloadinvoiceButton);
        return this;
    }

    public PaymentPage verifydownloadfile(String fileName) {
        driver.verification().assertFileExists(fileName ,"File is not downloaded");
        return this;
    }
}
