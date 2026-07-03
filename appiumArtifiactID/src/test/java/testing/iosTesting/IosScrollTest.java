package testing.iosTesting;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.Test;


import java.util.HashMap;
import java.util.Map;

public class IosScrollTest extends IosBaseTest{

    @Test
    public void IOSScrollTest() throws InterruptedException {
        WebElement ele = driver.findElement(AppiumBy.accessibilityId("Web View"));
        Map<String, Object> params = new HashMap<>();
        params.put("direction","down");
        params.put("element",((RemoteWebElement)ele).getId());
        driver.executeScript("mobile:scroll",params);
        driver.findElement(AppiumBy.accessibilityId("Web View")).click();
        Thread.sleep(2000);
        driver.findElement(AppiumBy.xpath("//XCUIElementTypeButton[@name='BackButton']")).click();
        driver.findElement(AppiumBy.accessibilityId("Picker View")).click();
        driver.findElement(AppiumBy.accessibilityId("Red color component value")).sendKeys("80");
        driver.findElement(AppiumBy.accessibilityId("Green color component value")).sendKeys("220");
        driver.findElement(AppiumBy.accessibilityId("Blue color component value")).sendKeys("105");
        String str = driver.findElement(AppiumBy.accessibilityId("Blue color component value")).getText();
        System.out.println("Your number is "+str);

    }
}
