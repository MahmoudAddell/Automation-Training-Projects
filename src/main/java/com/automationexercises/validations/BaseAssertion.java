package com.automationexercises.validations;

import com.automationexercises.FileUtils;
import com.automationexercises.Utils.actions.ElementActions;
import com.automationexercises.Utils.WaitManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

 public abstract class BaseAssertion {
    protected  WebDriver driver;
    protected  WaitManager waitManager;
    protected  ElementActions elementActions;
    protected BaseAssertion(){

    }

    protected BaseAssertion(WebDriver driver) {
        this.driver = driver;
        this.waitManager = new WaitManager(driver);
        this.elementActions = new ElementActions(driver);
    }
    protected abstract void assertTrue(boolean condition, String message);
        protected abstract void assertFalse(boolean condition, String message);
        protected abstract void assertEquals(String actual, String expected, String message);

        public BaseAssertion Equals(String actual, String expected , String message) {
        assertEquals(actual, expected, message);
        return this;
    }
       public void iselementvisible(By locator) {
      boolean flag = waitManager.fluentWait().until(driver1 ->{
           try {
               driver1.findElement(locator).isDisplayed();
               return true;
           }catch (Exception e){
                return false;
           }
         });
       assertTrue(flag, "Element is not displayed" + locator);
       }

       //verify pageurl
     public void assertpageurl(String expectedurl){
         String actualurl = driver.getCurrentUrl();
         assertEquals(actualurl, expectedurl, "Current URL does not match expected URL");
     }

     public void assertpagetitle(String expectedtitle){
         String actualtitle = driver.getTitle();
         assertEquals(actualtitle, expectedtitle, "Current page title does not match expected page title");
     }

     public void assertFileExists(String fileName , String message) {
         waitManager.fluentWait().until(driver1 -> (FileUtils.isFileDownloaded(fileName)));
         assertTrue(FileUtils.isFileDownloaded(fileName), message);
     }
}
