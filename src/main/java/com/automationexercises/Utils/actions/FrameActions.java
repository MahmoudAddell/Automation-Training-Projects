package com.automationexercises.Utils.actions;

import com.automationexercises.Utils.WaitManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FrameActions {
  private final   WebDriver driver;
   private final WaitManager waitManager;

   public FrameActions(WebDriver driver) {
       this.driver = driver;
       this.waitManager = new WaitManager(driver);
   }

 /**
    * Switch to a frame using its index. The index is zero-based, meaning the first frame has an index of 0.
     * @param index The index of the frame to switch to.
  */
   public void switchToFrameByIndex(int index){
       waitManager.fluentWait().until(d -> {
           try {
               d.switchTo().frame(index);
               return true;
           } catch (Exception e) {
               return false;
           }
       });
   }

   /**
    * Switch to a frame using its name or ID. The name or ID should be unique within the page.
     * @param nameOrId The name or ID of the frame to switch to.
    */

    public void switchToFrameByNameOrId(String nameOrId){
         waitManager.fluentWait().until(d -> {
              try {
                d.switchTo().frame(nameOrId);
                return true;
              } catch (Exception e) {
                return false;
              }
         });
    }

    /**
     * Switch to a frame using a WebElement that represents the frame. This is useful when the frame does not have a name or ID, or when you want to switch to a frame based on its position in the DOM.
     * @param framelocator The locator of the frame element to switch to.
     */
    public void switchToFrameByElement(By framelocator){
        waitManager.fluentWait().until(d -> {
            try {
                d.switchTo().frame(d.findElement(framelocator));
                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }


    /**
     *  Switch back to the default content of the page, which is outside of any frames. This is useful when you want to return to the main page after interacting with a frame.
     */
    public void switchToDefaultContent(){
        waitManager.fluentWait().until(d -> {
            try {
                d.switchTo().defaultContent();
                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }
}
