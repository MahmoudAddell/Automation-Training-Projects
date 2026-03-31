package com.automationexercises.validations;

import com.automationexercises.Utils.logs.LogsManager;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.asserts.SoftAssert;

public class Validation extends BaseAssertion {
    private static SoftAssert softAssert = new SoftAssert();
    private static boolean usedAssert = false;
    public Validation() {
        super();
    }
    public Validation(WebDriver driver) {
        super(driver);
    }

    @Override
    protected void assertTrue(boolean condition, String message) {
        usedAssert = true;
        softAssert.assertTrue( condition, message);
    }

    @Override
    protected void assertFalse(boolean condition, String message) {
        usedAssert = true;
        softAssert.assertFalse(condition, message);
    }

    @Override
    protected void assertEquals(String actual, String expected, String message) {
        usedAssert = true;
        softAssert.assertEquals(actual, expected, message);
    }
    public static void assertAll(ITestResult result) {
        if (!usedAssert)
            return;
        try {
            softAssert.assertAll();
        } catch (AssertionError e) {
            LogsManager.logError("Assertion failed: " + e.getMessage());
           result.setStatus(ITestResult.FAILURE);
           result.setThrowable(e);
        }
        finally {
            softAssert = new SoftAssert();
        }
    }

}
