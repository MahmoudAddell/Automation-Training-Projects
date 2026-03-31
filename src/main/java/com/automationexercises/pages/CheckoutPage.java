package com.automationexercises.pages;

import com.automationexercises.Utils.dataReader.PropertyReader;
import com.automationexercises.Utils.logs.LogsManager;
import com.automationexercises.drivers.GUIdriver;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CheckoutPage {
    private GUIdriver driver ;

    public CheckoutPage(GUIdriver driver) {
        this.driver = driver;
    }


    //variables
    private String CheckoutEndpoint = "/checkout";

    //locators
    private By NameLocator(String address){
        return By.xpath("//ul[@id='"+address+"']/li[@class='address_firstname address_lastname']");
    }
    private By companyLocator(String address){
        return By.xpath("//ul[@id='"+address+"']/li[@class='address_address1 address_address2'][1]");
    }
    private By address1Locator(String address){
        return By.xpath("//ul[@id='"+address+"']/li[@class='address_address1 address_address2'][2]");
    }
    private By address2Locator(String address){
        return By.xpath("//ul[@id='"+address+"']/li[@class='address_address1 address_address2'][3]");
    }
    private By CityStatePostcodeLocator(String address){
        return By.xpath("//ul[@id='"+address+"']/li[@class='address_city address_state_name address_postcode']");
    }
    private By countryLocator(String address){
        return By.xpath("//ul[@id='"+address+"']/li[@class='address_country_name']");
    }
    private By phoneLocator(String address){
        return By.xpath("//ul[@id='"+address+"']/li[@class='address_phone']");
    }

    private By productNameLocator(String productName){
        return By.xpath("//h4 /a[.='"+productName+"']");
    }
    private By productPriceLocator(String productName){
        return By.xpath("//h4 /a[.='"+productName+"'] //following::td[@class='cart_price']/p");
    }
    private By productQuantityLocator(String productName){
        return By.xpath("//h4 /a[.='"+productName+"'] //following::td[@class='cart_quantity']/button");
    }
    private By productTotalLocator(String productName){
        return By.xpath("//h4 /a[.='"+productName+"'] //following::td[@class='cart_total']/p");
    }
    private By Totalprice = By.xpath("//td//b//following::p[@class='cart_total_price']");
    private By Totalamount = By.xpath("//td//b");
    private By placeorder = By.cssSelector("[href=\"/payment\"]");

    //method
    @Step("navigate to the product details page")
    public CheckoutPage navigate(){
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb") + CheckoutEndpoint);
        return this;
    }
    @Step("place order")
    public PaymentPage placeOrder(){
        driver.element().click(placeorder);
        return new PaymentPage(driver);
    }



    //validations
    @Step("verify user address details")
    public CheckoutPage verifyUserAddressDetails(String addressType, String title, String fname , String lname , String company , String address1 , String address2 ,
                                                  String city , String state , String postcode , String country , String phone)
    {
        driver.validation().Equals(driver.element().getText(NameLocator(addressType)),(title+". "+fname+" "+lname), addressType + " name is not correct")
                .Equals(driver.element().getText(companyLocator(addressType)),company, addressType + " company is not correct")
                .Equals(driver.element().getText(address1Locator(addressType)),address1, addressType + " address1 is not correct")
                .Equals(driver.element().getText(address2Locator(addressType)) ,address2, addressType + " address2 is not correct")
                .Equals(driver.element().getText(CityStatePostcodeLocator(addressType)),(postcode + " "+city+" " + state) , addressType + " city & state & postcode is not correct")
                .Equals(driver.element().getText(countryLocator(addressType)),country, addressType + " country is not correct")
                .Equals(driver.element().getText(phoneLocator(addressType)),phone, addressType + " phone is not correct");
        return this;
    }




    @Step("verify product details")
    public CheckoutPage verifyProductDetails(String productName , String productPrice , String productQuantity , String productTotal , String totalprice , String totalamount)
    {
        String actualName = driver.element().getText(productNameLocator(productName));
        String actualPrice = driver.element().getText(productPriceLocator(productName));
        String actualQuantity = driver.element().getText(productQuantityLocator(productName));
        String actualTotal = driver.element().getText(productTotalLocator(productName));
        String actualTotalamount = driver.element().getText(Totalamount);
        String actualTotalprice = driver.element().getText(Totalprice);

        LogsManager.logInfo("Cart Product Details: Name=" + actualName + ", Price=" + actualPrice + ", Qty=" + actualQuantity + ", Total=" + actualTotal + "Totalorice=" + actualTotalprice + "Totalamount=" + actualTotalamount);

        driver.validation().Equals(actualName, productName, "product name is not correct")
                .Equals(actualPrice,productPrice,"product price is not correct")
                .Equals(actualQuantity,productQuantity,"product quantity is not correct")
                .Equals(actualTotal,productTotal,"product total is not correct")
                .Equals(actualTotalamount,totalamount,"product total amount is not correct")
                .Equals(actualTotalprice,totalprice,"product total price is not correct") ;
        return this;
    }


}
