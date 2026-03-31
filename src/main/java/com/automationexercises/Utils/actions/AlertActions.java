package com.automationexercises.Utils.actions;

import com.automationexercises.Utils.WaitManager;
import com.automationexercises.Utils.logs.LogsManager;
import org.openqa.selenium.WebDriver;

public class AlertActions {
    private final WebDriver driver;
     private final WaitManager waitManager;


     public AlertActions(WebDriver driver) {
         this.driver = driver;
         this.waitManager = new WaitManager(driver);
     }

     /**
        * Accepts the currently displayed alert. This is typically used to confirm an action or acknowledge a message.
      */
        public void acceptAlert(){
            waitManager.fluentWait().until(d -> {
                try {
                    d.switchTo().alert().accept();
                    return true;
                } catch (Exception e) {
                    LogsManager.logError("Failed to accept alert: " , e.getMessage());
                    return false;
                }
            });
        }

        /**
        * Dismisses the currently displayed alert. This is typically used to cancel an action or close a message without confirming it.
         */
        public void dismissAlert(){
            waitManager.fluentWait().until(d -> {
                try {
                    d.switchTo().alert().dismiss();
                    return true;
                } catch (Exception e) {
                    LogsManager.logError("Failed to dismiss alert: " , e.getMessage());
                    return false;
                }
            });
        }

        /**
        * Retrieves the text displayed on the currently active alert. This can be useful for validating the content of the alert or for logging purposes.
         */
        public String getAlertText() {
           return waitManager.fluentWait().until(d -> {
                try {
                    String text = d.switchTo().alert().getText();
                    return !text.isEmpty() ? text : null;
                }
                catch (Exception e)
                {
                    LogsManager.logError("Failed to get alert text: " , e.getMessage());
                    return null;
                }
            });

        }

        /**
        * Sends the specified text to the currently active alert. This is typically used for prompts that require user input.
         */
        public void setInAlert(String text){
            waitManager.fluentWait().until(d -> {
                try {
                    d.switchTo().alert().sendKeys(text);
                    return true;
                } catch (Exception e) {
                    LogsManager.logError("Failed to set text in alert: " , e.getMessage());
                    return false;
                }
            });
        }
}
