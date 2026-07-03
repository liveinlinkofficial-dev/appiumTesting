package testing.iosTesting;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

public class IOSSlider extends IosBaseTest{

    @Test
    public void iOSLongPressTest(){

        //Xpath, className, IOS, iosChain, IOSPredcateString, accessbility id, id
        driver.findElement(AppiumBy.accessibilityId("Sliders")).click();
        driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeSlider[`value == '42%'`]")).sendKeys(".83%");
        driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeSlider[`value == '50%'`][1]")).sendKeys("0%");
        driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeSlider[`value == '84%'`]")).sendKeys("0%");
String str = driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeSlider[`value == '0%'`]")).getText();
System.out.println("YOur slider: "+str);

    }
}
