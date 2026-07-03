package testing.iosTesting;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class IOSSwipeTest extends IosBaseTest {

    @Test
    public void IOSSwipe(){
        Map<String, Object> params = new HashMap<>();
        params.put("bundleId","com.apple.mobileslideshow");
        driver.executeScript("mobile:launchApp",params);
        driver.findElement(AppiumBy.xpath("//XCUIElementTypeTabBar[@name='Tab Bar']/XCUIElementTypeOther[1]/XCUIElementTypeOther[3]/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]")).click();
        List<WebElement> allPhotos = driver.findElements(AppiumBy.iOSClassChain("**/XCUIElementTypeImage[`name == 'PXGGridLayout-Info'`]"));
        System.out.println(allPhotos.size());
        driver.findElement(AppiumBy.xpath("//XCUIElementTypeImage[@name='PXGGridLayout-Info' and @label='Photo, 10 October 2009, 2:39 AM']")).click();
        for(int i = 0;i<allPhotos.size();i++) {
            Map<String, Object> params1 = new HashMap<>();
            params1.put("direction", "left");
            driver.executeScript("mobile:swipe", params1);
        }

    }

}
