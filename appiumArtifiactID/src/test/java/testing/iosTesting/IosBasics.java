package testing.iosTesting;

import io.appium.java_client.AppiumBy;
import org.testng.annotations.Test;

public class IosBasics extends IosBaseTest{

    @Test
    public void IOSBasicTest(){

        //Xpath, className, IOS, iosChain, IOSPredcateString, accessbility id, id
        driver.findElement(AppiumBy.accessibilityId("Alert Views")).click();
//        driver.findElement(AppiumBy.xpath("//XCUIElementTypeStaticText[@name='Text Entry']"));
        driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`label == 'Text Entry'`]")).click();
        driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == 'Text Entry'`]")).sendKeys("Hello World");
        driver.findElement(AppiumBy.accessibilityId("OK")).click();

        driver.findElement(AppiumBy.iOSNsPredicateString("type =='XCUIElementTypeStaticText' AND value == 'Confirm / Cancel'")).click();
        String str = driver.findElement(AppiumBy.iOSNsPredicateString("labelBEGINSWITH[c] 'A message'")).getText();
        System.out.println("Your string "+str);
        driver.findElement(AppiumBy.iOSNsPredicateString("label == 'Confirm'")).click();
             //or
//        driver.findElement(AppiumBy.iOSNsPredicateString("type =='XCUIElementTypeStaticText' AND value BEGINSWITH[c] 'Confirm'"));
            //OR
//        driver.findElement(AppiumBy.iOSNsPredicateString("type =='XCUIElementTypeStaticText' AND value ENDSWITH[c] 'Confirm'"));

    }
}
