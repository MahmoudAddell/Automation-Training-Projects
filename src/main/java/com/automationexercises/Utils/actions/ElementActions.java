package com.automationexercises.Utils.actions;

import com.automationexercises.Utils.WaitManager;
import com.automationexercises.Utils.logs.LogsManager;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;


public class ElementActions {
    private final WebDriver driver;
    private final WaitManager waitManager;

    public ElementActions(WebDriver driver) {
         this.driver = driver;
         this.waitManager = new WaitManager(driver);
    }


    //clicking
    //هنكتب lambda expression

    public ElementActions click(By locator){
      waitManager.fluentWait().until(d -> {
          try {
             WebElement element =  d.findElement(locator);
              scrollToElementJs(locator);

                      element.click();
              LogsManager.logInfo("Clicked on element: ", locator.toString());
                return true;
          } catch (Exception e) {
             return false;
          }
       }
      );
      return this;
    }

    //typing
//هنكتب lambda expression
    public ElementActions type(By locator, String text){
        waitManager.fluentWait().until(d -> {
                    try {
                        WebElement element =  d.findElement(locator);
                        scrollToElementJs(locator);
                        element.clear();
                        element.sendKeys(text);
                            LogsManager.logInfo("Typed text: ", text, " into element: ", locator.toString());
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                }
        );
        return this;
    }

    //getting text
//هنكتب lambda expression

    public String getText(By locator){
      return   waitManager.fluentWait().until(d -> {
                    try {
                        WebElement element =  d.findElement(locator);
                        scrollToElementJs(locator);
                        String text= element.getText();
                            LogsManager.logInfo("Got text: ", text, " from element: ", locator.toString());
                        return !text.isEmpty() ? text : null;
                    } catch (Exception e) {
                        return null;
                    }
                }
        );
    }

public WebElement findElement(By locator) {
   return driver.findElement(locator);
}

public ElementActions scrollToElementJs(By locator) {

    ((JavascriptExecutor) driver)
            .executeScript("""
                    arguments[0].scrollIntoView({behavior:"auto",block:"center",inline:"center"});""",findElement(locator));
    return this;
}

public ElementActions UploadFile(By locator, String filePath) {
    String filedir = System.getProperty("user.dir") + filePath;
    waitManager.fluentWait().until(d -> {
                try {
                    WebElement element = d.findElement(locator);
                    scrollToElementJs(locator);

                    element.sendKeys(filedir);
                        LogsManager.logInfo("Uploaded file: ", filedir, " to element: ", locator.toString());
                    return true;
                } catch (Exception e) {
                    return false;
                }
            }
     );
    return this;
   }

   public ElementActions SelectOptionFromDropdown(By Locator, String value) {
    waitManager.fluentWait().until(d -> {
                try {
                    WebElement dropdown = d.findElement(Locator);
                    scrollToElementJs(Locator);
                    Select select = new Select(dropdown);
                    select.selectByVisibleText(value);

                        LogsManager.logInfo("Selected option: "+ value + " from dropdown: "+ Locator);
                    return true;
                } catch (Exception e) {
                    return false;
                }
            }
     );
    return this;
   }

   //hovering
    public ElementActions hover(By locator) {
        waitManager.fluentWait().until(d -> {
                    try {
                        WebElement element = d.findElement(locator);
                        scrollToElementJs(locator);
                        new Actions(d).moveToElement(element).perform();
                            LogsManager.logInfo("Hovered over element: " + locator);
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                }
        );
        return this;
    }


}
