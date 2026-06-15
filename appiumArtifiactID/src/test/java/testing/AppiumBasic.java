package testing;

import java.net.MalformedURLException;
import io.appium.java_client.AppiumBy;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AppiumBasic extends BaseTest {

	@Test
	public void wifiSettingName() throws MalformedURLException {
		driver.findElement(AppiumBy.accessibilityId("Preference")).click();
		driver.findElement(AppiumBy.accessibilityId("3. Preference dependencies")).click();
		driver.findElement(AppiumBy.id("android:id/checkbox")).click();
		driver.findElement(AppiumBy.xpath("(//android.widget.RelativeLayout)[2]")).click();
		String alertTitle = driver.findElement(AppiumBy.id("android:id/alertTitle")).getText();
		Assert.assertEquals(alertTitle,"WiFi Settings");
		driver.findElement(AppiumBy.id("android:id/edit")).sendKeys("Azad wifi");
		driver.findElements(AppiumBy.className("android.widget.Button")).get(1).click();


	}
}

